
package org.spongepowered.asm.mixin.injection.selectors;

/**
 * Since the contract of {@link TargetSelector#parse} prohibits returing <tt>
 * null</tt>, instances of this selector are returned when supplied arguments
 * are unparseable in order to throw exceptions only during validation.
 */
public class InvalidSelector implements ITargetSelector {
    
    /**
     * The original input string, used in error messages
     */
    private String input;
    
    /**
     * The cause of the parser failure, emitted from {@link #validate}
     */
    private Throwable cause;
    
    public InvalidSelector(Throwable cause) {
        this(cause, null);
    }
    
    public InvalidSelector(String input) {
        this(null, input);
    }
    
    public InvalidSelector(Throwable cause, String input) {
        this.input = input;
        this.cause = cause;
    }
    
    @Override
    public String toString() {
        if (this.cause != null) {
            return String.format("%s: %s", this.cause.getClass().getName(), this.cause.getMessage());
        }
        return this.input;
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.selectors.ITargetSelector
     *      #next()
     */
    @Override
    public ITargetSelector next() {
        return null;
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.selectors.ITargetSelector
     *      #configure(ITargetSelector.Configure, java.lang.String[])
     */
    @Override
    public ITargetSelector configure(Configure request, String... args) {
        return this;
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.selectors.ITargetSelector
     *      #validate()
     */
    @Override
    public ITargetSelector validate() throws InvalidSelectorException {
        if (this.cause instanceof InvalidSelectorException) {
            throw (InvalidSelectorException)this.cause;
        }
        String message = "Error parsing target selector";
        if (this.input != null) {
            message += ", the input was in an unexpected format: " + this.input;
        }
        if (this.cause != null) {
            throw new InvalidSelectorException(message, this.cause);
        }
        throw new InvalidSelectorException(message);
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.selectors.ITargetSelector
     *      #attach(ISelectorContext)
     */
    @Override
    public ITargetSelector attach(ISelectorContext context) throws InvalidSelectorException {
        return this;
    }
    
    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.selectors.ITargetSelector
     *      #getMinMatchCount()
     */
    @Override
    public int getMinMatchCount() {
        return 0;
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.selectors.ITargetSelector
     *      #getMaxMatchCount()
     */
    @Override
    public int getMaxMatchCount() {
        return 0;
    }

    /* (non-Javadoc)
     * @see org.spongepowered.asm.mixin.injection.selectors.ITargetSelector
     *      #match(org.spongepowered.asm.util.asm.ElementNode)
     */
    @Override
    public <TNode> MatchResult match(ElementNode<TNode> node) {
        this.validate();
        return MatchResult.NONE;
    }

}
