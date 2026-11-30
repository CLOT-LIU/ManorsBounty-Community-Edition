package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber
public class HackedThornsAttackedProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingAttackEvent event) {
        if (event != null && event.getEntity() != null) {
            HackedThornsAttackedProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getSource(), (Entity)event.getEntity());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity) {
        HackedThornsAttackedProcedure.execute(null, world, x, y, z, damagesource, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity) {
        LivingEntity _livEnt0;
        if (damagesource == null || entity == null) {
            return;
        }
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get()) && entity instanceof Player && damagesource.isIndirect()) {
            LivingEntity _livEnt;
            double d = Math.random();
            int n = entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get()).getAmplifier() : 0;
            if (d < Math.min(0.8, Math.max((double)(n + 1) * 0.08, 0.0))) {
                entity.invulnerableTime += 16;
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
    }
}

