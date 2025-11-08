package io.github.afamiliarquiet.be_a_doll.diary;

import io.github.afamiliarquiet.be_a_doll.BeADoll;
import io.github.afamiliarquiet.be_a_doll.item.DollcraftItem;
import io.github.afamiliarquiet.be_a_doll.item.RibbonItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Rarity;

import java.util.List;
import java.util.Optional;

public class BeACollector {
	public static final Item CARVING_KNIFE = registerItem("carving_knife",
		new DollcraftItem(BeADoll.Variant.WOODEN, 4f, -2.4f, new Item.Settings()
			.maxDamage(310).maxCount(1)));
	public static final Item MODELING_TOOL = registerItem("modeling_tool",
		new DollcraftItem(BeADoll.Variant.CLAY, 2f, -1.3f, new Item.Settings()
			.maxDamage(310).maxCount(1)));
	public static final Item SEWING_NEEDLE = registerItem("sewing_needle",
		new DollcraftItem(BeADoll.Variant.CLOTH, 3f, -2f, new Item.Settings()
			.maxDamage(310).maxCount(1)));
	public static final Item FLUSH_CUTTER = registerItem("flush_cutter",
		new DollcraftItem(BeADoll.Variant.PLASTIC, 2.5f, -1.6f, new Item.Settings()
			.maxDamage(310).maxCount(1)));
	public static final Item WATCHMAKERS_SCREWDRIVER = registerItem("watchmakers_screwdriver",
		new DollcraftItem(BeADoll.Variant.CLOCKWORK, 3.5f, -2.4f, new Item.Settings()
			.maxDamage(310).maxCount(1)));

	public static final Item ESSENCE_FRAGMENT = registerItem("essence_fragment", Item::new, new Item.Settings()
		.maxCount(1)
		.rarity(Rarity.EPIC)
		.component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true)
		.component(DOLL_VARIANT_COMPONENT, BeADoll.Variant.REPRESSED)
		.component(DataComponentTypes.FOOD, new FoodComponent(
			0, 0, true, 3.1f, Optional.empty(),
			List.of(
				new FoodComponent.StatusEffectEntry(new StatusEffectInstance(BeAWitch.FRAGMENTED, 7200, 5), 1),
				new FoodComponent.StatusEffectEntry(new StatusEffectInstance(StatusEffects.INSTANT_DAMAGE, 1, 0), 1)//,
//				new PlaySoundConsumeEffect(RegistryEntry.of(BeABirdwatcher.ESSENCE_EAT_HEY_WAIT_WHAT_DO_YOU_MEAN_EATEN))
			)
		))
	);

	public static final Item DOLL_RIBBON = registerItem("ribbon", new RibbonItem(new Item.Settings()));



	public static void inquireAboutTheCollection() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(itemGroup -> {
			itemGroup.addAfter(Items.BRUSH, CARVING_KNIFE, MODELING_TOOL, SEWING_NEEDLE, FLUSH_CUTTER, WATCHMAKERS_SCREWDRIVER, DOLL_RIBBON);
		});
	}



	public static Item registerItem(RegistryKey<Item> key, Item item) {
		if (item instanceof BlockItem blockItem) {
			blockItem.appendBlocks(Item.BLOCK_ITEMS, item);
		}

		return Registry.register(Registries.ITEM, key, item);
	}

	public static Item registerItem(String id, Item item) {
		return registerItem(key(id), item);
	}

	public static RegistryKey<Item> key(String thing) {
		return RegistryKey.of(RegistryKeys.ITEM, BeADoll.id(thing));
	}
}
