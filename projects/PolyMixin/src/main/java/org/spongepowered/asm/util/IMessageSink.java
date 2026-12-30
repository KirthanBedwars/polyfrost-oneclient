
package org.spongepowered.asm.util;

/**
 * Interface for generic message consumers
 */
public interface IMessageSink {

    /**
     * Add a new message
     * 
     * @param format Message format
     * @param args Message args
     */
    public abstract void addMessage(String format, Object... args);

}
