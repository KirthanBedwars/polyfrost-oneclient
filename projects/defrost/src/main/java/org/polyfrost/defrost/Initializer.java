

package org.polyfrost.defrost;

import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import lombok.SneakyThrows;
import org.polyfrost.defrost.api.v0.compat.CompatProvider;
import org.polyfrost.defrost.api.v0.tweak.GameLauncher;
import org.polyfrost.defrost.util.PathConverter;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

/**
 * @since 0.0.1
 */
public class Initializer {
    @SneakyThrows
    public static void init(String[] args) {
        DefrostImpl defrostImpl = DefrostImpl.INSTANCE;
        if (defrostImpl.getAndSetInitialized()) {
            throw new UnsupportedOperationException("Cannot relaunch Defrost");
        }
        defrostImpl.initialize(args);
    }

    private static GameLauncher parseArguments(String[] args, Set<CompatProvider> providers) {
        OptionParser parser = new OptionParser();
        parser.allowsUnrecognizedOptions();

        OptionSpec<Path> gameDirOpt = parser.accepts("gameDir", "The game directory")
                .withRequiredArg()
                .withValuesConvertedBy(PathConverter.INSTANCE);
        for (CompatProvider provider : providers) {
            provider.populateArgumentParser(parser);
        }
        OptionSpec<String> rest = parser.nonOptions();

        OptionSet options = parser.parse(args);

        Path gameDir = options.valueOf(gameDirOpt);
        for (CompatProvider provider : providers) {
            provider.collectArgumentValues(options);
        }
        List<String> remainder = options.valuesOf(rest);

//        return new DefrostLauncher(gameDir, remainder);
        return null;
    }
}
