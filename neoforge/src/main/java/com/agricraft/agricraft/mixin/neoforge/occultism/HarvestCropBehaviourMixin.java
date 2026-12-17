package com.agricraft.agricraft.mixin.neoforge.occultism;

import com.agricraft.agricraft.compat.occultism.OccultismCrops;
import com.klikli_dev.occultism.common.entity.ai.behaviour.HarvestCropBehaviour;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Lets the Occultism Foliot Farmer harvest AgriCraft crops.
 * <p>
 * The farmer harvests every mature vanilla crop in a 5x5 area around its target by breaking the block and placing a
 * fresh one. For an AgriCraft crop that would also break the crop sticks and lose the plant's genetics, and an
 * AgriCraft crop is not a vanilla crop anyway, so the farmer skipped it. Each block the farmer looks at in that area
 * now goes through AgriCraft's own harvest first: a mature AgriCraft crop drops its products and returns to its
 * after-harvest stage, its sticks and seed stay in place, and the farmer's own vanilla crop check still skips it.
 */
@Mixin(HarvestCropBehaviour.class)
public abstract class HarvestCropBehaviourMixin {

	@WrapOperation(method = "tick(Lcom/klikli_dev/occultism/common/entity/spirit/SpiritEntity;)V",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"))
	private BlockState agricraft$harvestAgriCrop(Level level, BlockPos pos, Operation<BlockState> original) {
		if (OccultismCrops.isAgriCrop(level, pos)) {
			OccultismCrops.harvest(level, pos);
		}
		return original.call(level, pos);
	}
}
