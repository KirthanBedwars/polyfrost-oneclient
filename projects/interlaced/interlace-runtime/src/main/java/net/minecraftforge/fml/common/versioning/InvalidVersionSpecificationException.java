

package net.minecraftforge.fml.common.versioning;



/**
 * Occurs when a version is invalid.
 *
 */
public class InvalidVersionSpecificationException extends Exception
{
    private static final long serialVersionUID = 1L;

    public InvalidVersionSpecificationException( String message )
    {
        super( message );
    }
}
