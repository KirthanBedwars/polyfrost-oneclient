
use hyper::{Body, Method, Request, Response};
use redis::Pipeline;
use serde::Deserialize;
use url::Url;

use crate::mojang::JWTPrincipal;
use crate::util::UrlForRequest;
use crate::{global_application_config, make_error, RequestContext};

#[derive(Deserialize, Debug)]
pub struct Rule {
    /// The path of this endpoint in our api.
    #[serde(rename = "http-path")]
    pub http_path: String,
    /// The path of this endpoint in the hypixel API.
    #[serde(rename = "hypixel-path")]
    pub hypixel_path: String,
    /// Additional path segments will be transformed into query arguments with names accordion to this array.
    /// If there are extra or missing arguments this endpoint errors
    #[serde(rename = "query-arguments")]
    pub query_arguments: Vec<String>,
    // TODO: filters
}

pub async fn respond_to(
    context: &mut RequestContext,
    path: &str,
    principal: JWTPrincipal,
) -> anyhow::Result<Option<Response<Body>>> {
    for rule in &global_application_config.rules {
        if let Some(prefix) = path.strip_prefix(&rule.http_path) {
            let parts = prefix
                .split('/')
                .filter(|it| !it.is_empty())
                .collect::<Vec<_>>();
            let mut query_parts: Vec<(String, String)> =
                Vec::with_capacity(rule.query_arguments.len());
            let mut part_iter = parts.iter();
            for query_argument in &rule.query_arguments {
                let Some(next_part) = part_iter.next() else {
                    return make_error(
                        400,
                        format!("Missing query argument {}", query_argument).as_str(),
                    )
                    .map(Some);
                };
                query_parts.push((query_argument.clone(), (*next_part).to_owned()));
            }
            if let Some(extra) = part_iter.next() {
                return make_error(
                    400,
                    format!("Superfluous query argument {:?}", extra).as_str(),
                )
                .map(Some);
            }
            let url = Url::parse_with_params(rule.hypixel_path.as_str(), query_parts)?;
            let mut diagnostics_key = String::new();
            for part in parts {
                if !diagnostics_key.is_empty() {
                    diagnostics_key.push(':');
                }
                diagnostics_key.push_str(part);
            }
            let bucket = principal.ratelimit_key();
            let resp: ((), (), u64) = Pipeline::new()
                .zincr(
                    format!("hypixel:request:{}", rule.http_path),
                    diagnostics_key,
                    1,
                )
                .cmd("EXPIRE")
                .arg(&bucket)
                .arg(global_application_config.rate_limit_lifespan.as_secs())
                .arg("NX")
                .incr(&bucket, 1)
                .query_async(&mut context.redis_client.0)
                .await?;
            global_application_config
                .prometheus
                .requests
                .with_label_values(&[&rule.http_path, &rule.hypixel_path])
                .inc();
            let bucket_usage = resp.2;
            if bucket_usage > global_application_config.rate_limit_bucket
                && !global_application_config.allow_anonymous
            {
                return make_error(429, "Rate limit exceeded").map(Some);
            }

            let hypixel_request = Request::builder()
                .url(url)?
                .method(Method::GET)
                .header("API-Key", &global_application_config.hypixel_token.0)
                .body(Body::empty())?;
            let hypixel_response = global_application_config
                .client
                .request(hypixel_request)
                .await?;
            // TODO: add temporary global backoff when hitting an error (especially 429)
            if hypixel_response.status().as_u16() != 200 {
                return make_error(502, "Failed to request hypixel upstream").map(Some);
            }
            return Ok(Some(
                Response::builder()
                    .header("Age", "0")
                    .header("Cache-Control", "public, s-maxage=60, max-age=300")
                    .header("Content-Type", "application/json")
                    .body(hypixel_response.into_body())?,
            ));
        }
    }
    Ok(None)
}
