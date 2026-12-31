package net.mcreator.worldstudiosworld.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Holder;

import net.mcreator.worldstudiosworld.init.WorldstudiosWorldModBiomes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements WorldstudiosWorldModBiomes.WorldstudiosWorldModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> worldstudios_world_dimensionTypeReference;
	@Unique
	private HolderGetter<MaterialRule> worldstudios_world_materialRuleLookup;

	@WrapMethod(method = "materialRule")
	public Holder<MaterialRule> materialRule(Operation<Holder<MaterialRule>> original) {
		Holder<MaterialRule> retval = original.call();
		if (this.worldstudios_world_dimensionTypeReference != null) {
			retval = Holder.direct(WorldstudiosWorldModBiomes.adaptMaterialRule(retval.value(), this.worldstudios_world_dimensionTypeReference, this.worldstudios_world_materialRuleLookup));
		}
		return retval;
	}

	@Override
	public void setworldstudios_worldReferences(Holder<DimensionType> dimensionType, HolderGetter<MaterialRule> materialRules) {
		this.worldstudios_world_dimensionTypeReference = dimensionType;
		this.worldstudios_world_materialRuleLookup = materialRules;
	}
}