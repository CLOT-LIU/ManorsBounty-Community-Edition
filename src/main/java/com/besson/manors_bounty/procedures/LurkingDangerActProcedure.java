package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class LurkingDangerActProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingAttackEvent event) {
        if (event != null && event.getEntity() != null) {
            LurkingDangerActProcedure.execute((Event)event, event.getSource().getEntity());
        }
    }

    public static void execute(Entity sourceentity) {
        LurkingDangerActProcedure.execute(null, sourceentity);
    }

    private static void execute(@Nullable Event event, Entity sourceentity) {
        LivingEntity _livEnt1;
        if (sourceentity == null) {
            return;
        }
        if (sourceentity instanceof Player && sourceentity instanceof LivingEntity && (_livEnt1 = (LivingEntity)sourceentity).hasEffect((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get())) {
            sourceentity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
                capability.LurkingDangerSneakingTick = -10.0;
                capability.markSyncDirty();
            });
        }
    }
}

