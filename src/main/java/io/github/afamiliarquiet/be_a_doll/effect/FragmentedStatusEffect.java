package io.github.afamiliarquiet.be_a_doll.effect;

import io.github.afamiliarquiet.be_a_doll.diary.BeAWitch;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.particle.DefaultParticleType;
import net.minecraft.particle.ParticleType;

// this could theoretically be what overflow extends. but i feel like the duelling vibe works better without doing that
public class FragmentedStatusEffect extends StatusEffect {
	// sadly 1.20.1 doesn't support custom potion effect swirls (without more work).
	@SuppressWarnings({"FieldCanBeLocal", "unused"})
	private final ParticleType<DefaultParticleType> particleEffect;

	public FragmentedStatusEffect(StatusEffectCategory category, int color, ParticleType<DefaultParticleType> particleEffect) {
		super(category, color);
		this.particleEffect = particleEffect;
	}

	@Override
	public void onApplied(LivingEntity entity, AttributeContainer attributes, int amplifier) {
		BeAWitch.annihilate(entity, entity.getStatusEffect(BeAWitch.OVERFLOWING.value()), entity.getStatusEffect(BeAWitch.FRAGMENTED.value()));
		super.onApplied(entity, attributes, amplifier);
	}
}
