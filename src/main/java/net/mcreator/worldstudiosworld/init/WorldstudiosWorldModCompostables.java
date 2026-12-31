/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.worldstudiosworld.init;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.component.Compostable;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;

@EventBusSubscriber
public class WorldstudiosWorldModCompostables {
	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(WorldstudiosWorldModBlocks.SOULDUST_LEAVES.get().asItem(),
				(builder, _, _) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("worldstudios_world", "compostable/souldust_leaves_composting")))));
		event.modify(WorldstudiosWorldModBlocks.GIRTREE_LEAVES.get().asItem(),
				(builder, _, _) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("worldstudios_world", "compostable/girtree_leaves_composting")))));
		event.modify(WorldstudiosWorldModBlocks.CHORUS_LEAVES.get().asItem(),
				(builder, _, _) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("worldstudios_world", "compostable/chorus_leaves_composting")))));
	}
}