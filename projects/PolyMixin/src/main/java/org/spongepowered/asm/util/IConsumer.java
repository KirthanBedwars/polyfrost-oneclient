
package org.spongepowered.asm.util;

/**
 * No Java 8 here but I need this interface
 * 
 * @param <TItem> Consumed item type
 */
public interface IConsumer<TItem> {

    /**
     * Accept the supplied item
     * 
     * @param item item to consume
     */
    public abstract void accept(TItem item);
    
}
