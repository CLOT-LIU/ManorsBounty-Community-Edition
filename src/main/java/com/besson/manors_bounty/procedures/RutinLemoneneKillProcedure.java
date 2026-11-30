package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class RutinLemoneneKillProcedure {
    @SubscribeEvent
    public static void onLivingDropXp(LivingExperienceDropEvent event) {
        if (event != null && event.getEntity() != null) {
            RutinLemoneneKillProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getAttackingPlayer(), event.getDroppedExperience());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity sourceentity, double droppedexperience) {
        RutinLemoneneKillProcedure.execute(null, world, x, y, z, sourceentity, droppedexperience);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity sourceentity, double droppedexperience) {
        LivingEntity _livEnt0;
        if (sourceentity == null) {
            return;
        }
        if (sourceentity instanceof LivingEntity && (_livEnt0 = (LivingEntity)sourceentity).hasEffect((MobEffect)ManorsBountyModMobEffects.RUTIN_LEMONENE.get()) && world instanceof ServerLevel) {
            int n;
            LivingEntity _livEnt;
            ServerLevel _level = (ServerLevel)world;
            double d = droppedexperience * 0.1 * (5.0 + (double)(1 + (sourceentity instanceof LivingEntity && (_livEnt = (LivingEntity)sourceentity).hasEffect((MobEffect)ManorsBountyModMobEffects.RUTIN_LEMONENE.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.RUTIN_LEMONENE.get()).getAmplifier() : 0)) * 0.25);
            double d2 = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rutin_lemonene_max_level;
            if (sourceentity instanceof Player) {
                Player _plr = (Player)sourceentity;
                n = _plr.experienceLevel;
            } else {
                n = 0;
            }
            _level.addFreshEntity((Entity)new ExperienceOrb((Level)_level, x, y, z, (int)Math.floor(d * (1.0 + Math.min(d2, (double)Math.max(n, 0)) * 0.0125))));
        }
    }
}

