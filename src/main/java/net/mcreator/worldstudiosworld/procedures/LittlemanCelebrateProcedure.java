package net.mcreator.worldstudiosworld.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.worldstudiosworld.entity.LittlemanEntity;
import net.mcreator.worldstudiosworld.WorldstudiosWorldMod;

public class LittlemanCelebrateProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.walkAnimation.isMoving()) && !(entity instanceof LittlemanEntity _datEntL1 && _datEntL1.getEntityData().get(LittlemanEntity.DATA_is_celebrating))) {
			if (Math.random() <= 0.25) {
				if (entity instanceof LittlemanEntity _datEntSetL)
					_datEntSetL.getEntityData().set(LittlemanEntity.DATA_is_celebrating, true);
				WorldstudiosWorldMod.queueServerWork(65, () -> {
					if (entity instanceof LittlemanEntity _datEntSetL)
						_datEntSetL.getEntityData().set(LittlemanEntity.DATA_is_celebrating, false);
				});
			}
		}
	}
}