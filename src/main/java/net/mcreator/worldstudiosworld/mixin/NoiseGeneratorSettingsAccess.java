package net.mcreator.worldstudiosworld.mixin;

import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.core.Holder;

/** Lets the generated SurfaceRules class add material rules for its end biomes. */
@Mixin(NoiseGeneratorSettings.class)
public interface NoiseGeneratorSettingsAccess {
	@Accessor("materialRule")
	@Mutable
	void endbiomes$setMaterialRule(Holder<MaterialRule> materialRule);
}