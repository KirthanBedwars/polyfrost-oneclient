

package me.lucko.spark.paper.api;

/**
 * Used to indicate the version of the spark module API supported by the Paper server.
 *
 * <p>This allows spark to add/deprecate callback methods in the {@link PaperSparkModule} interface,
 * but know at runtime whether they will actually be called by Paper.</p>
 */
public enum Compatibility {

    /**
     * Indicates that Paper supports version 1.0 of the spark module API.
     */
    VERSION_1_0

}
