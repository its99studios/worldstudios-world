package net.mcreator.worldstudiosworld.endbiomes;

import net.minecraft.world.level.levelgen.synth.PerlinNoise;

/** Implemented on {@link Climate.Sampler} by {@code ClimateSamplerMixin}. */
public interface SamplerHooks {
	PerlinNoise getEndBiomesSampler();

	void setSeed(long seed);

	long getSeed();
}