
package org.lwjgl.util.generator.opengl;

import org.lwjgl.util.generator.Utils;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.*;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.TypeElement;
import javax.lang.model.util.ElementFilter;

/**
 * Generator tool for creating the ContexCapabilities class
 *
 *          2010-04-09 23:57:40Z spasi $
 */
@SupportedAnnotationTypes({ "*" })
@SupportedSourceVersion(SourceVersion.RELEASE_6)
@SupportedOptions({ "generatechecks", "contextspecific" })
public class GLGeneratorProcessor extends AbstractProcessor {

	private static boolean first_round = true;

	@Override
	public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
		if ( roundEnv.processingOver() || !first_round ) {
			System.exit(0);
			return true;
		}
		Map<String, String> options = processingEnv.getOptions();
		boolean generate_error_checks = options.containsKey("generatechecks");
		boolean context_specific = options.containsKey("contextspecific");
		try {
			generateContextCapabilitiesSource(ElementFilter.typesIn(roundEnv.getRootElements()), context_specific, generate_error_checks);
			first_round = false;
			return true;
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	private void generateContextCapabilitiesSource(Set<TypeElement> templates, boolean context_specific, boolean generate_error_checks) throws IOException {
		PrintWriter writer = new PrintWriter(processingEnv.getFiler().createSourceFile("org.lwjgl.opengl." + Utils.CONTEXT_CAPS_CLASS_NAME, processingEnv.getElementUtils().getPackageElement("org.lwjgl.opengl")).openWriter());
		writer.println("/* MACHINE GENERATED FILE, DO NOT EDIT */");
		writer.println();
		writer.println("package org.lwjgl.opengl;");
		writer.println();
		writer.println("import org.lwjgl.LWJGLException;");
		writer.println("import org.lwjgl.LWJGLUtil;");
		writer.println("import java.util.Set;");
		writer.println("import java.util.HashSet;");
		writer.println();
		GLCapabilitiesGenerator.generateClassPrologue(writer, context_specific, generate_error_checks);
		for ( TypeElement interface_decl : templates ) {
			if ( interface_decl.getKind().isInterface() ) {
				if ( Utils.isFinal(interface_decl) ) {
					GLCapabilitiesGenerator.generateField(writer, interface_decl);
				}
			}
		}
		writer.println();
		for ( TypeElement interface_decl : templates ) {
			if ( interface_decl.getKind().isInterface() ) {
				GLCapabilitiesGenerator.generateSymbolAddresses(processingEnv, writer, interface_decl);
			}
		}
		writer.println();
		if ( context_specific ) {
			for ( TypeElement interface_decl : templates ) {
				if ( interface_decl.getKind().isInterface() ) {
					GLCapabilitiesGenerator.generateAddressesInitializers(processingEnv, writer, interface_decl);
				}
			}
			writer.println();
		}

		writer.println("\tprivate static void remove(Set supported_extensions, String extension) {");
		writer.println("\t\tLWJGLUtil.log(extension + \" was reported as available but an entry point is missing\");");
		writer.println("\t\tsupported_extensions.remove(extension);");
		writer.println("\t}\n");

		GLCapabilitiesGenerator.generateInitStubsPrologue(writer, context_specific);
		for ( TypeElement interface_decl : templates ) {
			if ( interface_decl.getKind().isInterface() ) {
				GLCapabilitiesGenerator.generateSuperClassAdds(writer, interface_decl, processingEnv);
			}
		}
		for ( TypeElement interface_decl : templates ) {
			if ( interface_decl.getKind().isInterface() ) {
				String simple_name = interface_decl.getSimpleName().toString();
				if ( "GL11".equals(simple_name) ) {
					continue;
				}
				GLCapabilitiesGenerator.generateInitStubs(processingEnv, writer, interface_decl, context_specific);
			}
		}
		GLCapabilitiesGenerator.generateInitStubsEpilogue(writer, context_specific);
		writer.println();
		writer.println("\tstatic void unloadAllStubs() {");
		if ( !context_specific ) {
			writer.println("\t\tif (!loaded_stubs)");
			writer.println("\t\t\treturn;");
			for ( TypeElement interface_decl : templates ) {
				if ( interface_decl.getKind().isInterface() ) {
					GLCapabilitiesGenerator.generateUnloadStubs(processingEnv, writer, interface_decl);
				}
			}
			writer.println("\t\tloaded_stubs = false;");
		}
		writer.println("\t}");
		writer.println();
		GLCapabilitiesGenerator.generateInitializerPrologue(writer);
		for ( TypeElement interface_decl : templates ) {
			if ( interface_decl.getKind().isInterface() ) {
				if ( Utils.isFinal(interface_decl) ) {
					GLCapabilitiesGenerator.generateInitializer(writer, interface_decl, processingEnv);
				}
			}
		}
		writer.println("\t\ttracker.init();");
		writer.println("\t}");
		writer.println("}");
		writer.close();
	}
}
