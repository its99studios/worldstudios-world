package net.mcreator.worldstudiosworld.block;

import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceGateBlock;

public class ChorusFenceGateBlock extends FenceGateBlock {
	public ChorusFenceGateBlock(BlockBehaviour.Properties properties) {
		super(WoodType.OAK, properties.sound(SoundType.WOOD).strength(3.5f, 5.25f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}