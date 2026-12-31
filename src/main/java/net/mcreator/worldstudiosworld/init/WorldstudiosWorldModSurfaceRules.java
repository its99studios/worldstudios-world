package net.mcreator.worldstudiosworld.init;

import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Holder;

import net.mcreator.worldstudiosworld.mixin.NoiseGeneratorSettingsAccess;

@EventBusSubscriber
public class WorldstudiosWorldModSurfaceRules {
	@SubscribeEvent
	public static void init(ServerAboutToStartEvent event) {
		LevelStem levelStem = event.getServer().registryAccess().lookupOrThrow(Registries.LEVEL_STEM).getValue(LevelStem.END);
		if (levelStem == null || !(levelStem.generator() instanceof NoiseBasedChunkGenerator generator))
			return;
		boolean hasEndBiomes = generator.getBiomeSource().possibleBiomes().stream().anyMatch(biome -> biome.unwrapKey().map(key -> key.identifier().getNamespace().equals("worldstudios_world")).orElse(false));
		if (!hasEndBiomes)
			return;
		NoiseGeneratorSettings noiseGeneratorSettings = generator.generatorSettings().value();
		registerSurfaceRules(Identifier.fromNamespaceAndPath("worldstudios_world", "voidlands"), noiseGeneratorSettings, Blocks.END_STONE.defaultBlockState(), WorldstudiosWorldModBlocks.VOIDED_END_STONE.get().defaultBlockState());
	}

	/** Must be called while the server starts, before its levels are created. */
	public static void registerSurfaceRules(Identifier biome, NoiseGeneratorSettings noiseGeneratorSettings, BlockState groundBlock, BlockState undergroundBlock) {
		HolderGetter<Biome> biomes = ServerLifecycleHooks.getCurrentServer().registryAccess().lookupOrThrow(Registries.BIOME);
		// The stone depth checks are the vanilla minecraft:on_floor and minecraft:under_floor material conditions
		MaterialRule rule = MaterialRules.ifTrue(MaterialRules.isBiome(biomes, ResourceKey.create(Registries.BIOME, biome)),
				MaterialRules.sequence(MaterialRules.ifTrue(MaterialRules.stoneDepthCheck(0, false, CaveSurface.FLOOR), MaterialRules.state(groundBlock)),
						MaterialRules.ifTrue(MaterialRules.stoneDepthCheck(0, true, CaveSurface.FLOOR), MaterialRules.state(undergroundBlock))));
		((NoiseGeneratorSettingsAccess) (Object) noiseGeneratorSettings).endbiomes$setMaterialRule(Holder.direct(MaterialRules.sequence(rule, noiseGeneratorSettings.materialRule().value())));
	}
}