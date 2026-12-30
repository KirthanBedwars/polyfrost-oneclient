
package org.spongepowered.asm.util;

/**
 * Re-entrance semaphore used to share re-entrance data with the metadata
 * service
 */
public class ReEntranceLock {
    
    /**
     * Max valid depth
     */
    private final int maxDepth;
    
    /**
     * Re-entrance depth
     */
    private int depth = 0;
    
    /**
     * Semaphore set when check exceeds a depth of 1
     */
    private boolean semaphore = false;
    
    public ReEntranceLock(int maxDepth) {
        this.maxDepth = maxDepth;
    }
    
    /**
     * Get max depth
     */
    public int getMaxDepth() {
        return this.maxDepth;
    }
    
    /**
     * Get current depth
     */
    public int getDepth() {
        return this.depth;
    }
    
    /**
     * Increase the re-entrance depth counter and set the semaphore if depth
     * exceeds max depth
     * 
     * @return fluent interface
     */
    public ReEntranceLock push() {
        this.depth++;
        this.checkAndSet();
        return this;
    }
    
    /**
     * Decrease the re-entrance depth
     * 
     * @return fluent interface
     */
    public ReEntranceLock pop() {
        if (this.depth == 0) {
            throw new IllegalStateException("ReEntranceLock pop() with zero depth");
        }
        
        this.depth--;
        return this;
    }
    
    /**
     * Run the depth check but do not set the semaphore
     * 
     * @return true if depth has exceeded max
     */
    public boolean check() {
        return this.depth > this.maxDepth;
    }
    
    /**
     * Run the depth check and set the semaphore if depth is exceeded
     * 
     * @return true if semaphore is set
     */
    public boolean checkAndSet() {
        return this.semaphore |= this.check();
    }
    
    /**
     * Set the semaphore
     * 
     * @return fluent interface
     */
    public ReEntranceLock set() {
        this.semaphore = true;
        return this;
    }
    
    /**
     * Get whether the semaphore is set
     */
    public boolean isSet() {
        return this.semaphore;
    }
    
    /**
     * Clear the semaphore
     * 
     * @return fluent interface
     */
    public ReEntranceLock clear() {
        this.semaphore = false;
        return this;
    }

}
