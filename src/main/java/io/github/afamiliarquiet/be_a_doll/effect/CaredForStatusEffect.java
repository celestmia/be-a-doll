package io.github.afamiliarquiet.be_a_doll.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

public class CaredForStatusEffect extends StatusEffect {
	private final float amount;

	public CaredForStatusEffect(StatusEffectCategory category, int color, float amount) {
		super(category, color);
		this.amount = amount;
	}

	@Override
	public void onRemoved(LivingEntity entity, AttributeContainer attributes, int amplifier) {
		entity.setAbsorptionAmount(entity.getAbsorptionAmount() - amount);
		super.onRemoved(entity, attributes, amplifier);
	}

	@Override
	public void onApplied(LivingEntity entity, AttributeContainer attributes, int amplifier) {
		entity.setAbsorptionAmount(entity.getAbsorptionAmount() + amount);
		super.onApplied(entity, attributes, amplifier);
	}
}
