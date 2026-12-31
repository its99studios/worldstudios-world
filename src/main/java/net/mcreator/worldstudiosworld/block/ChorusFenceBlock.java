package net.mcreator.worldstudiosworld.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class ChorusFenceBlock extends FenceBlock {
	public ChorusFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(3.5f, 5.25f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}