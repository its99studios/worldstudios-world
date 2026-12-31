package net.mcreator.worldstudiosworld.block;

import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.FenceGateBlock;

public class NacorFenceGateBlock extends FenceGateBlock {
	public NacorFenceGateBlock(BlockBehaviour.Properties properties) {
		super(WoodType.OAK, properties.sound(SoundType.WOOD).strength(6.5f, 9.75f).ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}