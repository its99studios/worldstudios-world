package net.mcreator.worldstudiosworld.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.biome.Climate;

import net.mcreator.worldstudiosworld.endbiomes.SamplerHooks;

import com.google.common.base.Preconditions;

/**
 * Gives every {@link Climate.Sampler} the world seed and a noise used to pick weighted custom end biomes.
 *
 * <p>Every mod generated with the End biomes plugin adds the {@link SamplerHooks} methods to this class, Mixin keeps
 * the implementation of whichever mod is applied first. The fields are @Unique so each implementation keeps its own.</p>
 */
@Mixin(Climate.Sampler.class)
public class ClimateSamplerMixin implements SamplerHooks {
	@Unique
	private Long seed = null;
	@Unique
	private PerlinNoise endBiomesSampler = null;

	@Override
	public void setSeed(long seed) {
		this.seed = seed;
	}

	@Override
	public long getSeed() {
		return this.seed;
	}

	@Override
	public PerlinNoise getEndBiomesSampler() {
		if (endBiomesSampler == null) {
			Preconditions.checkState(seed != null, "MultiNoiseSampler doesn't have a seed set, created using different method?");
			endBiomesSampler = new PerlinNoise(new WorldgenRandom(new LegacyRandomSource(seed)));
		}
		return endBiomesSampler;
	}
}