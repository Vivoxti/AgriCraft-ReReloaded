package com.agricraft.agricraft.mixin.neoforge.occultism;

import com.agricraft.agricraft.compat.occultism.OccultismCrops;
import com.klikli_dev.occultism.common.entity.ai.sensor.NearestCropSensor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Lets the Occultism Foliot Farmer find AgriCraft crops.
 * <p>
 * The farmer only looks for vanilla {@code CropBlock}s at max age standing on farmland. AgriCraft crops are not vanilla
 * crops, so a mature AgriCraft crop now counts as grown when AgriCraft says it can be harvested, and whatever soil
 * AgriCraft accepted under it counts as crop soil.
 */
@Mixin(NearestCropSensor.class)
public abstract class NearestCropSensorMixin {

	@Inject(method = "isGrowthCrop", at = @At("HEAD"), cancellable = true)
	private static void agricraft$agriCropIsGrown(Level level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (OccultismCrops.isAgriCrop(level, pos)) {
			cir.setReturnValue(OccultismCrops.isReady(level, pos));
		}
	}

	@Inject(method = "isCropSoil", at = @At("HEAD"), cancellable = true)
	private static void agricraft$soilUnderAgriCrop(Level level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		if (OccultismCrops.isAgriCrop(level, pos.above())) {
			cir.setReturnValue(true);
		}
	}
}
