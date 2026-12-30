
package org.spongepowered.asm.service;

/**
 * Error to throw when no service is available in the current environment
 */
public class ServiceNotAvailableError extends Error {

    private static final long serialVersionUID = 1L;

    public ServiceNotAvailableError(String message) {
        super(message);
    }

}
