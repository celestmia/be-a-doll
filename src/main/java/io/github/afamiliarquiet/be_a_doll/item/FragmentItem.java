package io.github.afamiliarquiet.be_a_doll.item;

import com.mojang.datafixers.util.Pair;
import io.github.afamiliarquiet.be_a_doll.BeADoll;
import io.github.afamiliarquiet.be_a_doll.diary.BeACollector;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtOps;

public class FragmentItem extends Item {
	private static final String COMPONENTS_TAG = "components";

	public FragmentItem(Settings settings) {
		super(settings);
	}

	public BeADoll.Variant getVariant(ItemStack stack) {
		NbtCompound components = stack.getSubNbt(COMPONENTS_TAG);
		if (components == null) {
			return BeADoll.Variant.REPRESSED;
		}
		NbtCompound variantComponent = components.getCompound(BeACollector.DOLL_VARIANT_COMPONENT_TAG);
		return BeADoll.Variant.CODEC.decode(NbtOps.INSTANCE, variantComponent)
			.result().map(Pair::getFirst).orElse(BeADoll.Variant.REPRESSED);
	}

	public void setVariant(ItemStack stack, BeADoll.Variant variant) {
		NbtCompound components = stack.getOrCreateSubNbt(COMPONENTS_TAG);
		NbtCompound variantComponent = components.getCompound(BeACollector.DOLL_VARIANT_COMPONENT_TAG);
		BeADoll.Variant.CODEC.encode(variant, NbtOps.INSTANCE, variantComponent);
		components.put(BeACollector.DOLL_VARIANT_COMPONENT_TAG, variantComponent);
	}
}
