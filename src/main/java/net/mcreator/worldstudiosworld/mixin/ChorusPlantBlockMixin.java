package net.mcreator.worldstudiosworld.mixin;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.ChorusPlantBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.core.BlockPos;

import net.mcreator.worldstudiosworld.init.WorldstudiosWorldModBlocks;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;

/** Lets chorus plants survive on and connect down to this mod's end stone blocks. */
@Mixin(ChorusPlantBlock.class)
public abstract class ChorusPlantBlockMixin {
	@ModifyReturnValue(method = "canSurvive", at = @At("RETURN"))
	private boolean canSurviveOnEndstone(boolean canSurvive, @Local(argsOnly = true) LevelReader world, @Local(argsOnly = true) BlockPos pos) {
		return canSurvive || supportsChorus(world.getBlockState(pos.below()));
	}

	@ModifyReturnValue(method = "getStateForPlacement(Lnet/minecraft/world/item/context/BlockPlaceContext;)Lnet/minecraft/world/level/block/state/BlockState;", at = @At("RETURN"))
	private BlockState connectOnPlacement(BlockState plant, @Local(argsOnly = true) BlockPlaceContext ctx) {
		if (ctx.canPlace() && (plant.is(Blocks.CHORUS_PLANT) || plant.is(Blocks.CHORUS_FLOWER)) && supportsChorus(ctx.getLevel().getBlockState(ctx.getClickedPos().below())))
			return plant.trySetValue(BlockStateProperties.DOWN, true);
		return plant;
	}

	@ModifyReturnValue(method = "getStateWithConnections", at = @At("RETURN"))
	private static BlockState connectWithEndstone(BlockState state, @Local(argsOnly = true) BlockGetter blockGetter, @Local(argsOnly = true) BlockPos blockPos) {
		return isEndstone(blockGetter.getBlockState(blockPos.below())) ? state.trySetValue(BlockStateProperties.DOWN, true) : state;
	}

	@Unique
	private static boolean isEndstone(BlockState state) {
		return state.is(WorldstudiosWorldModBlocks.END_NEZIUM_ORE.get()) || state.is(WorldstudiosWorldModBlocks.HALFSTONE.get()) || state.is(WorldstudiosWorldModBlocks.DARKSTONE.get());
	}

	@Unique
	private static boolean supportsChorus(BlockState state) {
		return isEndstone(state) || state.is(Blocks.END_STONE);
	}
}