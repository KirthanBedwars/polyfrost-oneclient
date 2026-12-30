

package org.polyfrost.defrost.api.v0.compat;

import joptsimple.OptionParser;
import joptsimple.OptionSet;
import org.polyfrost.defrost.api.v0.tweak.GameTweak;

import java.util.Collection;
import java.util.Optional;

/**
 * @since 0.0.1
 */
public interface CompatProvider {
    Collection<Package> provideImplementationPackages();

    void populateArgumentParser(OptionParser parser);

    void collectArgumentValues(OptionSet optionSet);

    Optional<GameTweak> provideTweaker();
}
