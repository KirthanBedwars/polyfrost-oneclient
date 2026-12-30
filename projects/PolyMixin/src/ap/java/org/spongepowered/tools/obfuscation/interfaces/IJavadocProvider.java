
package org.spongepowered.tools.obfuscation.interfaces;

import javax.lang.model.element.Element;

/**
 * Provides javadoc. What else did you expect?
 */
public interface IJavadocProvider {

    /**
     * Get javadoc on element
     * 
     * @param element Element to fetch javadoc for
     * @return javadoc
     */
    public abstract String getJavadoc(Element element);

}
