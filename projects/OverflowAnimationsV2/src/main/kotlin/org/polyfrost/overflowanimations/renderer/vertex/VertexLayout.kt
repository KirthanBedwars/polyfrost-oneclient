

package org.polyfrost.overflowanimations.renderer.vertex

//? if 26.2 {
/*import com.mojang.blaze3d.PrimitiveTopology
*///?}
import com.mojang.blaze3d.vertex.BufferBuilder
import com.mojang.blaze3d.vertex.ByteBufferBuilder
//? if <26.3 {
/*import com.mojang.blaze3d.vertex.VertexFormat
*///?}
//? if <26.2 {
/*import com.mojang.blaze3d.vertex.VertexFormat.Mode
*///?} elif >=26.4 {
import com.mojang.blaze3d.vertex.VertexFormat
//?}
//? if >=26.3 {
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology
//?}
//? if 26.3 {
/*import com.mojang.renderpearl.api.vertex.VertexFormat
*///?}

//? if <26.2 {
/*data class VertexLayout(val vertexFormat: VertexFormat, val primitiveTopology: Mode) {
*///?} else {
data class VertexLayout(val vertexFormat: VertexFormat, val primitiveTopology: PrimitiveTopology) {
//?}
    fun buffer(byteBufferBuilder: ByteBufferBuilder) = BufferBuilder(byteBufferBuilder, primitiveTopology, vertexFormat)
}
