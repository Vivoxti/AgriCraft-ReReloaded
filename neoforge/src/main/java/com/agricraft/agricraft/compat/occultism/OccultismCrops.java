package com.agricraft.agricraft.compat.occultism;

import com.agricraft.agricraft.api.AgriApi;
import com.agricraft.agricraft.api.compat.ExternalHarvestSupport;
import com.agricraft.agricraft.common.block.CropBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;

/** AgriCraft crop checks shared by the Occultism Foliot Farmer mixins (kept outside the mixin package, which mixin code may not reference). */
public final class OccultismCrops {
	private OccultismCrops() {}

	public static boolean isAgriCrop(Level level, BlockPos pos) {
		return level.getBlockState(pos).getBlock() instanceof CropBlock;
	}

	/** Whether the AgriCraft crop at {@code pos} can be harvested right now, the same rule a player right click uses. */
	public static boolean isReady(Level level, BlockPos pos) {
		var external = ExternalHarvestSupport.inspect(level, pos);
		if (external != ExternalHarvestSupport.Availability.UNHANDLED) {
			return external == ExternalHarvestSupport.Availability.READY;
		}
		return AgriApi.getCrop(level, pos).map(crop -> crop.hasPlant() && crop.canBeHarvested()).orElse(false);
	}

	/**
	 * Harvests the AgriCraft crop at {@code pos} with AgriCraft's own logic: the products drop in the world, the plant
	 * returns to its after-harvest stage, and the crop sticks, seed and genetics stay in place.
	 */
	public static void harvest(Level level, BlockPos pos) {
		if (level.isClientSide() || !isReady(level, pos)) {
			return;
		}
		if (AgriApi.harvest(level, pos, stack -> CropBlock.spawnItem(level, pos, stack))) {
			level.playSound(null, pos, SoundEvents.CROP_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
		}
	}
}
