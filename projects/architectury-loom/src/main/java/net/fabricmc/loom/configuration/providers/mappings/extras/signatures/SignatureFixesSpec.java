

package net.fabricmc.loom.configuration.providers.mappings.extras.signatures;

import org.jetbrains.annotations.ApiStatus;

import net.fabricmc.loom.api.mappings.layered.MappingContext;
import net.fabricmc.loom.api.mappings.layered.spec.FileSpec;
import net.fabricmc.loom.api.mappings.layered.spec.MappingsSpec;

@ApiStatus.Experimental
public record SignatureFixesSpec(FileSpec fileSpec) implements MappingsSpec<SignatureFixesLayerImpl> {
	@Override
	public SignatureFixesLayerImpl createLayer(MappingContext context) {
		return new SignatureFixesLayerImpl(fileSpec.get(context));
	}
}
