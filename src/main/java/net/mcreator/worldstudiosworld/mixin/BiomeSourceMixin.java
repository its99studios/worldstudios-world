package net.mcreator.worldstudiosworld.mixin;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.core.Holder;

import java.util.Set;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

/** Hook that lets {@link TheEndBiomeSourceMixin} add custom biomes to {@link BiomeSource#possibleBiomes()}. */
@Mixin(BiomeSource.class)
public abstract class BiomeSourceMixin {
	@ModifyReturnValue(method = "possibleBiomes", at = @At("RETURN"))
	private Set<Holder<Biome>> modifyPossibleBiomes(Set<Holder<Biome>> biomes) {
		return modifyBiomeSet(biomes);
	}

	/** Overridden by {@link TheEndBiomeSourceMixin}. */
	protected Set<Holder<Biome>> modifyBiomeSet(Set<Holder<Biome>> biomes) {
		return biomes;
	}
}