

package me.lucko.spark.common.platform.world;

/**
 * Information about a given chunk.
 *
 * @param <E> the type used to describe entities
 */
public interface ChunkInfo<E> {

    int getX();

    int getZ();

    CountMap<E> getEntityCounts();

    /**
     * Converts entity type {@link E} to a string.
     *
     * @param type the entity type
     * @return a string
     */
    String entityTypeName(E type);

}
