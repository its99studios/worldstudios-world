package net.mcreator.worldstudiosworld.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelReader;
import net.minecraft.util.ARGB;
import net.minecraft.core.BlockPos;

public class ERRNOTABLOCKBlock extends Block {
	public ERRNOTABLOCKBlock(BlockBehaviour.Properties properties) {
		super(properties.mapColor(MapColor.NONE).sound(SoundType.EMPTY).strength(-1, 3600000).jumpFactor(2f).pushReaction(PushReaction.IMMOVEABLE).postProcess((bs, br, bp) -> bp).emissiveRendering(bs -> true).instrument(NoteBlockInstrument.HAT));
	}

	@Override
	public Integer getBeaconColorMultiplier(BlockState state, LevelReader world, BlockPos pos, BlockPos beaconPos) {
		return ARGB.opaque(-16777216);
	}
}