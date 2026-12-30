package dev.rdh.sarcio.mixin.mem.alloc.util;

import dev.rdh.sarcio.Feature;
import java.util.Random;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Feature("mem.alloc.direction_lookups")
@Mixin(Direction.class)
abstract class DirectionMixin {
	@Shadow @Final private static Direction[] ALL;
	@Shadow @Final private Vec3i normal;
	@Shadow @Final private int opposite;

	/**
	 * @reason reuse direction vector's offsets
	 */
	@Overwrite
	public int getOffsetX() {
		return this.normal.getX();
	}

	/**
	 * @reason reuse direction vector's offsets
	 */
	@Overwrite
	public int getOffsetY() {
		return this.normal.getY();
	}

	/**
	 * @reason reuse direction vector's offsets
	 */
	@Overwrite
	public int getOffsetZ() {
		return this.normal.getZ();
	}

	/**
	 * @reason skip a modulo
	 */
	@Overwrite
	public Direction getOpposite() {
		return ALL[this.opposite];
	}

	/**
	 * @reason save some allocations
	 */
	@Overwrite
	public static Direction pick(Random rand) {
		return ALL[rand.nextInt(ALL.length)];
	}
}
