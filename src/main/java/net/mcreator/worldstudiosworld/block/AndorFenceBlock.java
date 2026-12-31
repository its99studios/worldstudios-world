package net.mcreator.worldstudiosworld.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class AndorFenceBlock extends FenceBlock {
	public AndorFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(5f, 7.5f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}