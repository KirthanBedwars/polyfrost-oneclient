

package org.polyfrost.overflowanimations.util

import net.minecraft.client.Minecraft
import net.minecraft.util.Mth
import net.minecraft.util.profiling.Profiler
import net.minecraft.world.inventory.InventoryMenu
import net.minecraft.world.level.GameType
import net.minecraft.world.phys.shapes.BooleanOp
import net.minecraft.world.phys.shapes.Shapes
import net.minecraft.world.phys.shapes.VoxelShape
import org.polyfrost.overflowanimations.OverflowAnimationsConstants

fun toRadians(angle: Float) = angle * Mth.DEG_TO_RAD

fun expandVoxelShape(shape: VoxelShape, value: Double): VoxelShape {
    var voxelShape = Shapes.empty()
    shape.toAabbs().forEach { aabb ->
        voxelShape = Shapes.join(voxelShape, Shapes.create(aabb.inflate(value)), BooleanOp.OR)
    }
    return voxelShape
}

fun isSingleplayer(): Boolean {
    val server = Minecraft.getInstance().singleplayerServer
    return server != null && server.isSingleplayer
}

fun reinitializeInventorySlots() {
    val player = Minecraft.getInstance().player
    if (player != null && player.gameMode() != GameType.CREATIVE) {
        // Re-initialize the inventory, to reset the slot positions modified by "Old Crafting Slots Position"
        player.inventoryMenu = InventoryMenu(
            player.inventory,
            !player.level().isClientSide,
            player
        )
    }
}

fun profile(name: String, lambda: () -> Unit) {
    val profiler = Profiler.get()
    profiler.push("${OverflowAnimationsConstants.MOD_ID}_$name")
    lambda()
    profiler.pop()
}
