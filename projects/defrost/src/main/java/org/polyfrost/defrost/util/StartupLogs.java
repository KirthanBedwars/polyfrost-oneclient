package org.polyfrost.defrost.util;

import lombok.experimental.UtilityClass;
import org.apache.logging.log4j.Logger;
import org.polyfrost.defrost.DefrostImpl;
import org.polyfrost.defrost.api.v0.Defrost;
import org.polyfrost.defrost.api.v0.compat.CompatProvider;

import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * @author xtrm
 * @since 0.0.1
 */
@UtilityClass
public class StartupLogs {
    public void printInitializationLogs(Logger logger, Supplier<Set<CompatProvider>> fetchCompatProviders) {
        // Initial defrost library info
        Package pkg = DefrostImpl.class.getPackage();
        if (pkg == null) {
            throw new IllegalStateException("No Defrost package defined, aborting.");
        }

        String implTitle = pkg.getImplementationTitle();
        String implVersion = pkg.getImplementationVersion();
        String vendor = pkg.getImplementationVendor();
        logger.info(
                "Initializing {} v{} by {}",
                implTitle, implVersion, vendor
        );

        Package apiPkg = Defrost.class.getPackage();
        // Let compat providers provide packages too
        Set<CompatProvider> compatProviders = fetchCompatProviders.get();
        List<Package> implementationPackages = compatProviders.stream()
                .flatMap(it -> it.provideImplementationPackages().stream())
                .collect(Collectors.toList());
        printImplementations(logger, apiPkg, implementationPackages);

        // JVM and OS info
        String jvmVersion = System.getProperty("java.version");
        String jvmVendor = System.getProperty("java.vendor");
        String osName = System.getProperty("os.name");
        String osVersion = System.getProperty("os.version");
        String osArch = System.getProperty("os.arch");
        logger.info(
                "JVM {} by {} running on {} {} ({})",
                jvmVersion, jvmVendor, osName, osVersion, osArch
        );

        // Check for OpenJ9, not that it's super useful to wran about since realistically-speaking
        // if we're running on OpenJ9, it was definitely not by accident. but just in case.
        if (System.getProperty("java.vm.name").contains("OpenJ9")) {
            logger.warn("Running on OpenJ9 JVM, which is known to have some issues. Continue at your own risk.");
        }

        // Finally, let's see where we're loading classes from
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        Class<?> classLoaderClass = classLoader.getClass();
        logger.info("Using {} class loader", classLoaderClass.getName());
    }

    private void printImplementations(Logger logger, Package apiPackage, List<Package> pkgs) {
        logger.info("Implementing the following ({}) specifications:", pkgs.size() + 1);
        if (apiPackage != null) {
            printProvidedPackageSpecification(logger, apiPackage);
        } else {
            logger.warn(" - API package not found");
        }
        for (Package pkg : pkgs) {
            if (pkg == null) {
                logger.warn(" - null package provided");
                continue;
            }
            printProvidedPackageSpecification(logger, pkg);
        }
    }

    private void printProvidedPackageSpecification(Logger logger, Package pkg) {
        String title = pkg.getSpecificationTitle();
        String version = pkg.getSpecificationVersion();
        String vendor = pkg.getSpecificationVendor();
        logger.info(
                " - {} v{} by {}",
                title, version, vendor
        );
    }
}
