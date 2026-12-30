

package org.polyfrost.overflowanimations.handler.rendering.clouds

//? if 26.2 {
/*import com.mojang.blaze3d.GpuFormat
*///?}
//? if <26.3 {
/*import com.mojang.blaze3d.pipeline.BlendFunction
*///?}
//? if >=26.1 <26.3 {
/*import com.mojang.blaze3d.pipeline.ColorTargetState
*///?}
//? if <26.3 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline
*///?} elif >=26.4 {
import com.mojang.blaze3d.pipeline.RenderPipeline
//?}
//? if 26.3
//import com.mojang.renderpearl.api.GpuFormat
//? if >=26.3 {
import com.mojang.renderpearl.api.pipeline.BlendFunction
import com.mojang.renderpearl.api.pipeline.ColorTargetState
//?}
//? if 26.3 {
/*import com.mojang.renderpearl.api.pipeline.RenderPipeline
*///?}
import net.minecraft.client.CloudStatus
import org.polyfrost.overflowanimations.OverflowAnimations.location
import org.polyfrost.overflowanimations.handler.rendering.pipeline.registerPipeline
//? if >=26.1 {
import java.util.Optional
//?}

data class CloudPipelineSet(
    val defaultPipeline: RenderPipeline,
    val depthOnlyPipeline: RenderPipeline,
    val flatPipeline: RenderPipeline
) {
    companion object {
        fun create(name: String, snippet: RenderPipeline.Snippet): CloudPipelineSet {
            val defaultPipeline = registerPipeline(
                RenderPipeline.builder(snippet)
                    .withLocation(location("pipeline/$name"))
                    .build()
            )

            val depthOnlyPipeline = registerPipeline(
                RenderPipeline.builder(snippet)
                    .withLocation(location("pipeline/${name}_depth_only"))
                    //? if <26.1 {
                    /*.withBlend(BlendFunction.TRANSLUCENT)
                    .withColorWrite(false)
                    *///?} else {
                    .withColorTargetState(
                        ColorTargetState(
                            Optional.of(BlendFunction.TRANSLUCENT),
                    //?}
                            //? if >=26.2 <26.4 {
                            /*GpuFormat.RGBA8_UNORM,
                            *///?}
                            //? if >=26.1 {
                            ColorTargetState.WRITE_NONE
                        )
                    )
                            //?}
                    .build()
            )

            val flatPipeline = registerPipeline(
                RenderPipeline.builder(snippet)
                    .withLocation(location("pipeline/${name}_flat"))
                    .withCull(false)
                    .build()
            )

            return CloudPipelineSet(defaultPipeline, depthOnlyPipeline, flatPipeline)
        }
    }

    fun get(status: CloudStatus) = if (status == CloudStatus.FANCY)
        defaultPipeline
    else
        flatPipeline
}
