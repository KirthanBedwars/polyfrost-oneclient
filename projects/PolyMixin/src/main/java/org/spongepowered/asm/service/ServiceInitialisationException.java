
package org.spongepowered.asm.service;

/**
 * Exception thrown when a service fails during initialisation, expected if the
 * service is missing a dependency or is attempting to boot in an incompatible
 * environment
 */
public class ServiceInitialisationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ServiceInitialisationException() {
    }

    public ServiceInitialisationException(String message) {
        super(message);
    }

    public ServiceInitialisationException(Throwable cause) {
        super(cause);
    }

    public ServiceInitialisationException(String message, Throwable cause) {
        super(message, cause);
    }

}
