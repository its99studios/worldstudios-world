package net.mcreator.worldstudiosworld.block;

import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class GroundstoneBlock extends Block {
	public GroundstoneBlock(BlockBehaviour.Properties properties) {
		super(properties.mapColor(MapColor.STONE).sound(SoundType.BONE_BLOCK).strength(12f, 20f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.XYLOPHONE));
	}
}