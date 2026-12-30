

package me.lucko.spark.api.placeholder;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Resolves spark placeholders.
 *
 * <p>See <a href="https://spark.lucko.me/docs/misc/Placeholders">spark docs</a> for more info.</p>
 */
public interface PlaceholderResolver {

    /**
     * Resolves the given placeholder to a legacy formatted string.
     *
     * @param placeholder the placeholder to resolve
     * @return the resolved placeholder
     */
    @Nullable String resolveLegacyFormatting(@NonNull String placeholder);

    /**
     * Resolves the given placeholder to a text component serialised to json.
     *
     * @param placeholder the placeholder to resolve
     * @return the resolved placeholder
     */
    @Nullable String resolveComponentJson(@NonNull String placeholder);

}
