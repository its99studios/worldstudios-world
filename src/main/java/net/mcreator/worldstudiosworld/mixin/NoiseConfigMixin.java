package net.mcreator.worldstudiosworld.mixin;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.biome.Climate;

import net.mcreator.worldstudiosworld.endbiomes.SamplerHooks;

/** Hands the world seed to every {@link Climate.Sampler}: they are all created by {@link RandomState#createClimateSampler}. */
@Mixin(RandomState.class)
public class NoiseConfigMixin {
	@Inject(method = "createClimateSampler", at = @At("RETURN"))
	private void setSeed(CallbackInfoReturnable<Climate.Sampler> cir) {
		((SamplerHooks) (Object) cir.getReturnValue()).setSeed(((RandomState) (Object) this).seed());
	}
}