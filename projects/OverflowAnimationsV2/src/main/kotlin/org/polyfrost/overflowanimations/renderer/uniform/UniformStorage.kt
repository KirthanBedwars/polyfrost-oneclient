

package org.polyfrost.overflowanimations.renderer.uniform

//? if <26.3 {
/*import com.mojang.blaze3d.buffers.GpuBufferSlice
*///?}
import com.mojang.blaze3d.buffers.Std140SizeCalculator
//? if >=26.3 {
import com.mojang.renderpearl.api.buffers.GpuBufferSlice
//?}

interface UniformStorage : AutoCloseable {
    fun name(): String

    fun <T> set(key: UniformKey<T>, value: T): UniformStorage

    fun <T> get(key: UniformKey<T>): T?

    fun upload(): GpuBufferSlice

    override fun close()

    abstract class Builder {
        protected val keys = arrayListOf<UniformKey<*>>()
        protected val defaults = hashMapOf<UniformKey<*>, Any?>()
        protected val calculator = Std140SizeCalculator()

        fun <T> with(key: UniformKey<T>, defaultValue: T?): Builder {
            if (this.keys.contains(key)) {
                error("Cannot add key '${key.name}' to uniform storage builder as it already contains it!")
            } else {
                this.keys.add(key)
                this.defaults[key] = defaultValue
                key.serializer.size(this.calculator)
                return this
            }
        }

        fun <T> with(key: UniformKey<T>) = with(key, null)

        abstract fun build(): UniformStorage
    }
}
