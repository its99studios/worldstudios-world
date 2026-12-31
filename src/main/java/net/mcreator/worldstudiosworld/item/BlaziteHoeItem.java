package net.mcreator.worldstudiosworld.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class BlaziteHoeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 999, 11f, 0, 38, TagKey.create(Registries.ITEM, Identifier.parse("worldstudios_world:blazite_hoe_repair_items")));

	public BlaziteHoeItem(Item.Properties properties) {
		super(properties.hoe(TOOL_MATERIAL, 10f, 4f));
	}
}