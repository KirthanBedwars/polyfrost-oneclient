
package org.spongepowered.asm.mixin.injection.invoke.arg;

import org.spongepowered.asm.mixin.injection.ModifyArgs;

/**
 * Argument bundle class used in {@link ModifyArgs} callbacks. See the
 * documentation for {@link ModifyArgs} for details. Synthetic subclasses are
 * generated at runtime for specific injectors. 
 */
public abstract class Args {
    
    /**
     * Argument values
     */
    protected final Object[] values;

    /**
     * Ctor.
     * 
     * @param values argument values
     */
    protected Args(Object[] values) {
        this.values = values;
    }
    
    /**
     * Return the argument list size.
     * 
     * @return number of arguments available
     */
    public int size() {
        return this.values.length;
    }

    /**
     * Retrieve the argument value at the specified index
     * 
     * @param index argument index to retrieve
     * @param <T> the argument type
     * @return the argument value
     * @throws ArrayIndexOutOfBoundsException if a value outside the range of
     *      available arguments is accessed
     */
    @SuppressWarnings("unchecked")
    public <T> T get(int index) {
        return (T)this.values[index];
    }

    /**
     * Set (modify) the specified argument value. Internal verification is
     * performed upon supplied values and the following requirements are
     * enforced:
     * 
     * <ul>
     *   <li>Reference types must be assignable to the object type, or can be
     *      <tt>null</tt>.
     *   <li>Primitive types must match the target types exactly and <b>cannot
     *      </b> be <tt>null</tt>.
     * </ul>
     * 
     * @param index Argument index to set
     * @param value Argument value
     * @param <T> Argument type
     * @throws ArgumentIndexOutOfBoundsException if the specified argument index
     *      is outside the range of available arguments
     */
    public abstract <T> void set(int index, T value);

    /**
     * Set (modify) all argument values. The number and type of arguments
     * supplied to this method must precisely match the argument types in the
     * bundle. See {@link #set(int, Object)} for details.
     * 
     * @param values Argument values to set
     */
    public abstract void setAll(Object... values);
    
}