
package org.spongepowered.asm.util.throwables;

import org.spongepowered.asm.util.ConstraintParser.Constraint;

/**
 * Exception thrown when a constraint violation is encountered
 */
public class ConstraintViolationException extends Exception {

    private static final String MISSING_VALUE = "UNRESOLVED";

    private static final long serialVersionUID = 1L;
    
    private final Constraint constraint;
    
    private final String badValue;

    public ConstraintViolationException(Constraint constraint) {
        this.constraint = constraint;
        this.badValue = ConstraintViolationException.MISSING_VALUE;
    }

    public ConstraintViolationException(Constraint constraint, int badValue) {
        this.constraint = constraint;
        this.badValue = String.valueOf(badValue);
    }

    public ConstraintViolationException(String message, Constraint constraint) {
        super(message);
        this.constraint = constraint;
        this.badValue = ConstraintViolationException.MISSING_VALUE;
    }

    public ConstraintViolationException(String message, Constraint constraint, int badValue) {
        super(message);
        this.constraint = constraint;
        this.badValue = String.valueOf(badValue);
    }

    public ConstraintViolationException(Throwable cause, Constraint constraint) {
        super(cause);
        this.constraint = constraint;
        this.badValue = ConstraintViolationException.MISSING_VALUE;
    }

    public ConstraintViolationException(Throwable cause, Constraint constraint, int badValue) {
        super(cause);
        this.constraint = constraint;
        this.badValue = String.valueOf(badValue);
    }

    public ConstraintViolationException(String message, Throwable cause, Constraint constraint) {
        super(message, cause);
        this.constraint = constraint;
        this.badValue = ConstraintViolationException.MISSING_VALUE;
    }
    
    public ConstraintViolationException(String message, Throwable cause, Constraint constraint, int badValue) {
        super(message, cause);
        this.constraint = constraint;
        this.badValue = String.valueOf(badValue);
    }
    
    public Constraint getConstraint() {
        return this.constraint;
    }
    
    public String getBadValue() {
        return this.badValue;
    }

}
