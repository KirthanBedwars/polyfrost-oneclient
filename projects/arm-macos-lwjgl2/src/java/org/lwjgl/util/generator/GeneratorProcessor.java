
package org.lwjgl.util.generator;

import java.io.File;
import java.io.FileFilter;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.*;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.lang.model.util.ElementFilter;
import javax.tools.Diagnostic;

/**
 * Generator tool for creating the java classes and native code from an
 * annotated template java interface.
 *
 * @version $Revision$ $Id$
 */
@SupportedAnnotationTypes({ "*" })
@SupportedSourceVersion(SourceVersion.RELEASE_6)
@SupportedOptions({ "binpath", "typemap", "generatechecks", "contextspecific" })
public class GeneratorProcessor extends AbstractProcessor {

	private static boolean first_round = true;

	@Override
	public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
		if ( roundEnv.processingOver() || !first_round ) {
			System.exit(0);
			return true;
		}
		Map<String, String> options = processingEnv.getOptions();
		String typemap_classname = options.get("typemap");
		String bin_path = options.get("binpath");
		boolean generate_error_checks = options.containsKey("generatechecks");
		boolean context_specific = options.containsKey("contextspecific");
		if ( bin_path == null ) {
			throw new RuntimeException("No path specified for the bin directory with -Abinpath=<path>");
		}

		if ( typemap_classname == null ) {
			throw new RuntimeException("No TypeMap class name specified with -Atypemap=<class-name>");
		}

		Element lastFile = null;
		try {
			long generatorLM = getGeneratorLastModified(bin_path);
			TypeMap type_map = (TypeMap)(Class.forName(typemap_classname).newInstance());
			for ( Iterator<TypeElement> it = ElementFilter.typesIn(roundEnv.getRootElements()).iterator(); it.hasNext(); ) {
				lastFile = it.next();
				lastFile.accept(new GeneratorVisitor(processingEnv, type_map, generate_error_checks, context_specific, generatorLM), null);
			}
			first_round = false;
			return true;
		} catch (Exception e) {
			if ( lastFile == null ) {
				throw new RuntimeException(e);
			} else {
				throw new RuntimeException("\n-- Failed to process template: " + lastFile.asType().toString() + " --", e);
			}
		}
	}

	/**
	 * Gets the time of the latest change on the Generator classes.
	 *
	 * @return time of the latest change
	 */
	private static long getGeneratorLastModified(final String bin_path) {
		long lastModified = getDirectoryLastModified(bin_path, "/org/lwjgl/util/generator");
		lastModified = Math.max(lastModified, getDirectoryLastModified(bin_path, "/org/lwjgl/util/generator/openal"));
		lastModified = Math.max(lastModified, getDirectoryLastModified(bin_path, "/org/lwjgl/util/generator/opengl"));
		lastModified = Math.max(lastModified, getDirectoryLastModified(bin_path, "/org/lwjgl/util/generator/opencl"));

		return lastModified;
	}

	private static long getDirectoryLastModified(final String bin_path, final String path) {
		final File pck = new File(bin_path + path);
		if ( !pck.exists() || !pck.isDirectory() ) {
			return Long.MAX_VALUE;
		}

		final File[] classes = pck.listFiles(new FileFilter() {
			public boolean accept(final File pathname) {
				return pathname.isFile() && pathname.getName().endsWith(".class");
			}
		});

		if ( classes == null || classes.length == 0 ) {
			return Long.MAX_VALUE;
		}

		long lastModified = 0;

		for ( File clazz : classes ) {
			long lm = clazz.lastModified();
			if ( lastModified < lm ) {
				lastModified = lm;
			}
		}

		return lastModified;
	}

}
