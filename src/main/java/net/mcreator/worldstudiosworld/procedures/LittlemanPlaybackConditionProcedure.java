package net.mcreator.worldstudiosworld.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.worldstudiosworld.entity.LittlemanEntity;

public class LittlemanPlaybackConditionProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity instanceof LittlemanEntity _datEntL0 && _datEntL0.getEntityData().get(LittlemanEntity.DATA_is_celebrating);
	}
}