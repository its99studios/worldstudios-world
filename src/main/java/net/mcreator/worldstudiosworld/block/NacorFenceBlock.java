package net.mcreator.worldstudiosworld.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceBlock;

public class NacorFenceBlock extends FenceBlock {
	public NacorFenceBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(6.5f, 9.75f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}