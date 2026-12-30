

package org.polyfrost.overflowanimations.renderer.uniform

//? if <26.3 {
/*import com.mojang.blaze3d.buffers.GpuBuffer
*///?}
import com.mojang.blaze3d.buffers.Std140Builder
import com.mojang.blaze3d.systems.RenderSystem
//? if >=26.3 {
import com.mojang.renderpearl.api.buffers.GpuBuffer
//?}
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap

class DynamicUniformStorage : UniformStorage, AutoCloseable {
    val name: String

    private val keys: List<UniformKey<*>>
    private val values = Object2ObjectOpenHashMap<UniformKey<*>, Any?>()
    private val size: Int

    //? if <26.2 {
    /*private var buffer: GpuBuffer
    *///?}

    var isClosed = false
        private set

    private constructor(name: String, keys: List<UniformKey<*>>, defaults: Map<UniformKey<*>, Any?>, size: Int) {
        this.name = name
        this.keys = keys
        this.size = size
        for (key in this.keys) {
            this.values[key] = defaults[key]
        }

        //? if <26.2 {
        /*this.buffer = RenderSystem.getDevice().createBuffer(
            { "$name Uniform Buffer" },
            GpuBuffer.USAGE_UNIFORM or GpuBuffer.USAGE_MAP_WRITE,
            this.size.toLong()
        )
        *///?}
    }

    companion object {
        @JvmStatic
        fun builder(name: String) = Builder(name)
    }

    override fun name(): String = this.name

    override fun <T> set(key: UniformKey<T>, value: T) = if (this.isClosed) {
        error("Cannot set value in Uniform Storage (${this.name}) as it has been closed!")
    } else if (!this.keys.contains(key)) {
        error("Uniform storage does not contain key '${key.name}'!")
    } else {
        this.values[key] = value
        this
    }

    // set() only stores a value under a key of the same type
    @Suppress("UNCHECKED_CAST")
    override fun <T> get(key: UniformKey<T>) = if (!this.keys.contains(key)) null else this.values[key] as T?

    override fun upload() = if (this.isClosed) {
        error("Cannot upload Uniform Storage (${this.name}) as it has been closed!")
    } else {
        //? if <26.2 {
        /*RenderSystem.getDevice().createCommandEncoder().mapBuffer(this.buffer, false, true).use { view ->
            val builder = Std140Builder.intoBuffer(view.data())
        *///?} else {
        val device = RenderSystem.getDevice()
        val transientMemory = device.createCommandEncoder().transientMemory()
        val alignment = device.deviceInfo.limits.minUniformOffsetAlignment
        transientMemory.allocateGpuMapped(
            this.size.toLong(),
            alignment.toLong(),
            GpuBuffer.USAGE_UNIFORM
        ).use { view ->
            val builder = Std140Builder.intoBuffer(view.data)
        //?}
            for (key in this.keys) {
                val value = this.values[key]
                    ?: error("Failed to bind \"${key.name}\" in Uniform Storage (${this.name}) as value is not set!")

                // set() only stores a value under a key of the same type, so the key's serializer takes it
                @Suppress("UNCHECKED_CAST")
                val serializer = key.serializer as UniformSerializer<Any>
                serializer.put(builder, value)
            }

            //? if >=26.2 {
            view.slice
            //?}
        }

        //? if <26.2 {
        /*this.buffer.slice()
        *///?}
    }

    override fun close() {
        if (!this.isClosed) {
            this.isClosed = true
            this.values.clear()
            //? if <26.2 {
            /*this.buffer.close()
            *///?}
        }
    }

    class Builder(private val name: String) : UniformStorage.Builder() {
        override fun build(): DynamicUniformStorage {
            val size = this.calculator.get()
            if (size == 0) {
                error("Cannot build Uniform Storage (${this.name}) as it contains no uniforms!")
            } else {
                return DynamicUniformStorage(this.name, this.keys.toList(), HashMap(this.defaults), size)
            }
        }
    }
}
