package net.mcreator.worldstudiosworld.mixin;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.ChorusFlowerBlock;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.util.TriState;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.worldstudiosworld.init.WorldstudiosWorldModBlocks;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;

/** Lets chorus flowers survive on and grow from this mod's end stone blocks. */
@Mixin(ChorusFlowerBlock.class)
public abstract class ChorusFlowerBlockMixin {
	@ModifyReturnValue(method = "canSurvive", at = @At("RETURN"))
	private boolean canSurviveOnEndstone(boolean canSurvive, @Local(argsOnly = true) LevelReader world, @Local(argsOnly = true) BlockPos pos) {
		return canSurvive || isEndstone(world.getBlockState(pos.below()));
	}

	@WrapOperation(method = "randomTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;canSustainPlant(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/util/TriState;"))
	private TriState canSustainChorus(BlockState soil, BlockGetter world, BlockPos soilPos, Direction facing, BlockState plant, Operation<TriState> original) {
		return isEndstone(soil) ? TriState.TRUE : original.call(soil, world, soilPos, facing, plant);
	}

	@Unique
	private static boolean isEndstone(BlockState state) {
		return state.is(WorldstudiosWorldModBlocks.END_NEZIUM_ORE.get()) || state.is(WorldstudiosWorldModBlocks.HALFSTONE.get()) || state.is(WorldstudiosWorldModBlocks.DARKSTONE.get());
	}
}