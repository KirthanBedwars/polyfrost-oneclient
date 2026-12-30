
package org.spongepowered.asm.util;

/**
 * Mutable integer for use in collections
 */
public final class Counter {
    
    /**
     * Mutable int value 
     */
    public int value;
    
    @Override
    public boolean equals(Object obj) {
        return obj != null && obj.getClass() == Counter.class && ((Counter)obj).value == this.value;
    }
    
    @Override
    public int hashCode() {
        return this.value;
    }
    
}
