package net.mcreator.worldstudiosworld.init;

import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.biome.Biome;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.worldstudiosworld.endbiomes.TheEndBiomes;

@EventBusSubscriber
public class WorldstudiosWorldModEndBiomes {
	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			TheEndBiomes.addHighlandsBiome(biome("voidlands"), 2.0d);
			TheEndBiomes.addMidlandsBiome(biome("voidlands"), biome("voidlands"), 2.0d);
			TheEndBiomes.addBarrensBiome(biome("voidlands"), biome("voidlands"), 1.0d);
		});
	}

	private static ResourceKey<Biome> biome(String name) {
		return ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("worldstudios_world", name));
	}
}