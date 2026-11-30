package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber
public class HackedThornsKnockbackProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            HackedThornsKnockbackProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getSource(), (Entity)event.getEntity(), event.getSource().getEntity());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity, Entity sourceentity) {
        HackedThornsKnockbackProcedure.execute(null, world, x, y, z, damagesource, entity, sourceentity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity, Entity sourceentity) {
        LivingEntity _livEnt0;
        if (damagesource == null || entity == null || sourceentity == null) {
            return;
        }
        double knockback_strength = 0.0;
        double slowness_level = 0.0;
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get()) && !damagesource.isIndirect()) {
            LivingEntity _entity;
            LivingEntity _livEnt;
            LivingEntity _livEnt2;
            knockback_strength = 0.35 * (double)((entity instanceof LivingEntity && (_livEnt2 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get()) ? _livEnt2.getEffect((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get()).getAmplifier() : 0) + 1);
            Vec3 knockbackDirection = sourceentity.position().subtract(entity.position()).normalize().scale(knockback_strength);
            sourceentity.setDeltaMovement(knockbackDirection);
            double d = slowness_level = entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get()) ? (double)_livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get()).getAmplifier() : 0.0;
            if (slowness_level > 3.0) {
                slowness_level = 3.0;
            }
            if (sourceentity instanceof LivingEntity && !(_entity = (LivingEntity)sourceentity).level().isClientSide()) {
                _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 16, (int)slowness_level, false, true));
            }
            if (world instanceof Level) {
                Level _level = (Level)world;
                if (!_level.isClientSide()) {
                    _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.attack.knockback")), SoundSource.PLAYERS, 0.8f, 1.5f);
                } else {
                    _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.attack.knockback")), SoundSource.PLAYERS, 0.8f, 1.5f, false);
                }
            }
        }
    }

    private static /* synthetic */ double lambda$execute$1(Vec3 _center, Entity _entcnd) {
        return _entcnd.distanceToSqr(_center);
    }

    private static /* synthetic */ boolean lambda$execute$0(Entity e) {
        return true;
    }
}

