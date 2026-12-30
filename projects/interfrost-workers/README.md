# workers

a collection of core workers for Polyfrost/pulseflow apis

interfrost is forked from `modrinth/daedalus`.

## MSRV (Minimum Supported Rust Version)

the current MSRV is `1.80.0`, but the latest `nightly` version is recommended.
this is because the metadata server used `LazyLock` which was introduced in `1.80.0`.
if you are exclusively using `interfrost`, the MSRV is lower.
