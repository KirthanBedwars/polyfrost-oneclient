

package org.polyfrost.overflowanimations.handler.rendering.pipeline

//? if 26.2 {
/*import com.mojang.blaze3d.pipeline.BindGroupLayout
*///?}
//? if <26.3 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline
*///?}
//? if 26.2 {
/*import com.mojang.blaze3d.vertex.VertexFormat
*///?} elif >=26.4 {
import com.mojang.blaze3d.pipeline.RenderPipeline
import com.mojang.blaze3d.vertex.VertexFormat
//?}
//? if >=26.3 {
import com.mojang.renderpearl.api.pipeline.BindGroupLayout
//?}
//? if 26.3 {
/*import com.mojang.renderpearl.api.pipeline.RenderPipeline
*///?}
//? if >=26.3 {
import com.mojang.renderpearl.api.pipeline.ShaderType
//?}
//? if 26.3 {
/*import com.mojang.renderpearl.api.vertex.VertexFormat
*///?}
//? if <26.4
//import net.minecraft.client.renderer.pipeline.RenderPipelines
//? if >=26.1 {
import java.util.Optional
//?}

/**
 * Registers [pipeline] for precompilation on versions that allow it, and otherwise returns it as is.
 */
fun registerPipeline(pipeline: RenderPipeline): RenderPipeline =
    //? if <26.4 {
    /*RenderPipelines.register(pipeline)
    *///?} else
    pipeline // vanilla closes its precompile list during class init, so the pipeline compiles on first use

//? if >=26.2 {
fun RenderPipeline.Builder.withVertexFormat(vertexFormat: VertexFormat) = withVertexBinding(0, vertexFormat)
//?}

//? if >=26.2 {
fun RenderPipeline.Builder.withBindGroupLayouts(vararg layouts: BindGroupLayout): RenderPipeline.Builder {
    for (layout in layouts) {
        this.withBindGroupLayout(layout)
    }
//?}

    //? if >=26.2 {
    return this
}
    //?}

//? if <26.3 {
/*fun RenderPipeline.builder() = RenderPipeline.builder().apply {
    this.withVertexShader(vertexShader)
    this.withFragmentShader(fragmentShader)
*///?} else {
fun RenderPipeline.builder() = builderIgnoreDefines()
//?}

//? if >=26.3 {
fun RenderPipeline.builderIgnoreDefines(vararg ignoreDefines: String) = RenderPipeline.builder().apply {
    for ((type, path) in shaders) {
        if (type == ShaderType.VERTEX) {
            this.withVertexShader(path)
        } else if (type == ShaderType.FRAGMENT) {
            this.withFragmentShader(path)
        }
    }
//?}

    this.withPolygonMode(polygonMode)
    //? if <26.1 {
    /*this.withColorWrite(isWriteColor, isWriteAlpha)
    this.withDepthWrite(isWriteDepth)
    this.withDepthTestFunction(depthTestFunction)
    this.withDepthBias(depthBiasScaleFactor, depthBiasConstant)
    *///?} elif 26.1 {
    /*this.withColorTargetState(colorTargetState)
    *///?} else {
    this.withCull(isCull)
    //?}

    //? if >=26.1 {
    this.withDepthStencilState(Optional.ofNullable(depthStencilState))
    //?}
    //? if <26.2 {
    /*this.withCull(isCull)
    this.withVertexFormat(vertexFormat, vertexFormatMode)
    *///?}

    //? if <26.1 {
    /*if (blendFunction.isPresent) {
        this.withBlend(blendFunction.get())
    } else {
        this.withoutBlend()
    }
    *///?} elif >=26.2 {
    for ((index, state) in colorTargetStates.withIndex()) {
        if (state != null) {
            this.withColorTargetState(index, state)
        } else {
            this.withUnusedColorTargetState(index)
        }
    }
    //?}

    //? if >=26.2 {
    this.withPrimitiveTopology(primitiveTopology)
    for ((binding, vertexFormat) in vertexFormatBindings.withIndex()) {
        if (vertexFormat != null) {
            this.withVertexBinding(binding, vertexFormat)
        }
    }
    //?}

    for (define in shaderDefines.values) {
        //? if >=26.3 {
        if (define.key in ignoreDefines) {
            continue
        }
        //?}

        this.withShaderDefine(define.key) // Int and Float values aren't passed on yet, only the key
    }

    //? if <26.2 {
    /*for (description in uniforms) {
        this.withUniform(description.name, description.type)
    }
    *///?}

    //? if <26.2 {
    /*for (sampler in samplers) {
        this.withSampler(sampler)
    *///?} else {
    for (layout in bindGroupLayouts) {
        this.withBindGroupLayout(layout)
    //?}
    }
}
