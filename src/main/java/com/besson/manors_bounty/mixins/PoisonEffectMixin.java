package com.besson.manors_bounty.mixins;

import com.mojang.logging.LogUtils;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={MobEffectInstance.class})
public class PoisonEffectMixin {
    private static final Logger LOGGER = LogUtils.getLogger();

    @Inject(method={"applyEffect"}, at={@At(value="HEAD")}, cancellable=true)
    private void onApplyEffect(LivingEntity entity, CallbackInfo ci) {
        MobEffect effect = ((MobEffectInstance)(Object)this).getEffect();
        if (effect == MobEffects.POISON && entity.hasEffect((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get())) {
            int amplifier = entity.getEffect((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get()).getAmplifier();
            float healAmount = (float)((1.0 + (double)(amplifier + 1) * 0.15) * 1.0);
            entity.heal(healAmount);
            LOGGER.info("[PoisonHeal] Reversed poison! healed={}, amplifier={}", Float.valueOf(healAmount), amplifier);
            Level level = entity.level();
            if (level instanceof ServerLevel) {
                ServerLevel serverLevel = (ServerLevel)level;
                double x = entity.getX();
                double y = entity.getY() + (double)entity.getBbHeight() * 0.5;
                double z = entity.getZ();
                double w = (double)entity.getBbWidth() * 0.6;
                serverLevel.sendParticles((ParticleOptions)ParticleTypes.GLOW_SQUID_INK, x, y, z, 6, w, (double)entity.getBbHeight() * 0.3, w, 0.02);
            }
            ci.cancel();
        }
    }
}
