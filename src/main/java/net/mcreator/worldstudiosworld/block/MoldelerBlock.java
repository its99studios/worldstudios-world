package net.mcreator.worldstudiosworld.block;

import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class MoldelerBlock extends Block {
	public MoldelerBlock(BlockBehaviour.Properties properties) {
		super(properties.mapColor(MapColor.WOOD).sound(SoundType.DEEPSLATE).strength(1f, 10f).ignitedByLava().instrument(NoteBlockInstrument.BASS));
	}
}