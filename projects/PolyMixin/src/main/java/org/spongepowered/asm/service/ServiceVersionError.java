
package org.spongepowered.asm.service;

/**
 * Error to throw when loaded service is out of date or mismatched
 */
public class ServiceVersionError extends Error {

    private static final long serialVersionUID = 1L;

    public ServiceVersionError(String message) {
        super(message);
    }

}
