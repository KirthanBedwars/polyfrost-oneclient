
package org.spongepowered.asm.service;

/**
 * Class trackers are responsible for interacting with the class loading process
 * to for the purposes of tracking class load activity and class load
 * restrictions. This service component is entirely optional and services can
 * elect to return <tt>null</tt> if the platform does not support this
 * functionality.
 */
public interface IClassTracker {

    /**
     * Register an invalid class with the service classloader
     * 
     * @param className invalid class name
     */
    public abstract void registerInvalidClass(String className);

    /**
     * Check whether the specified class was already loaded by the service
     * classloader
     * 
     * @param className class name to check
     * @return true if the class was already loaded
     */
    public abstract boolean isClassLoaded(String className);

    /**
     * Check whether the specified class name is subject to any restrictions in
     * the context of this service
     * 
     * @param className class name to check
     * @return comma-separated list of restrictions, empty string if no
     *      restrictions apply
     */
    public abstract String getClassRestrictions(String className);

}
