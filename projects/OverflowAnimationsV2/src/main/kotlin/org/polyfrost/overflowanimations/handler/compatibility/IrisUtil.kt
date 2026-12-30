

package org.polyfrost.overflowanimations.handler.compatibility

//? if <26.3 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline
*///?} elif 26.3 {
/*import com.mojang.renderpearl.api.pipeline.RenderPipeline
*///?} else {
import com.mojang.blaze3d.pipeline.RenderPipeline
//?}
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
import java.lang.reflect.Method
import java.util.Arrays

object IrisUtil {
    private val pipelineCache = Object2ObjectOpenHashMap<RenderPipeline, IrisPipeline>()
    private var IRIS_INSTANCE: Any? = null
    private var IRIS_ASSIGN_PIPELINE_METHOD: Method? = null
    private var IRIS_SHADER_PACK_IN_USE_METHOD: Method? = null

    init {
        try {
            // API
            val irisApiClass = Class.forName("net.irisshaders.iris.api.v0.IrisApi")
            IRIS_INSTANCE = irisApiClass.getMethod("getInstance").invoke(null)
            IRIS_SHADER_PACK_IN_USE_METHOD = irisApiClass.getMethod("isShaderPackInUse")

            // Enums
            val irisProgramEnum = Class.forName("net.irisshaders.iris.api.v0.IrisProgram").asSubclass(Enum::class.java)
            Arrays.stream(IrisPipeline.VALUES).forEach { it.initialize(irisProgramEnum) }

            // Methods
            IRIS_ASSIGN_PIPELINE_METHOD = checkNotNull(IRIS_INSTANCE)::class.java.getMethod("assignPipeline", RenderPipeline::class.java, irisProgramEnum)
        } catch (_: Exception) {
        }
    }

    @JvmStatic
    fun isShaderPackInUse() = IRIS_SHADER_PACK_IN_USE_METHOD?.invoke(IRIS_INSTANCE) == true

    fun assignPipeline(pipeline: RenderPipeline, program: IrisPipeline) {
        try {
            if (pipelineCache.containsKey(pipeline) && pipelineCache[pipeline] == program) {
                return
            }

            pipelineCache[pipeline] = program
            IRIS_ASSIGN_PIPELINE_METHOD?.invoke(IRIS_INSTANCE, pipeline, program.internal())
        } catch (_: Exception) {
        }
    }
}
