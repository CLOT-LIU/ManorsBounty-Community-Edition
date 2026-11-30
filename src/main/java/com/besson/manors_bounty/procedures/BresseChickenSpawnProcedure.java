package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.entity.BresseChickenEntity;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class BresseChickenSpawnProcedure {
    @SubscribeEvent
    public static void onEntitySpawned(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if (entity.level().isClientSide()) {
            return;
        }
        if (!(entity instanceof BresseChickenEntity)) {
            return;
        }
        BresseChickenEntity chicken = (BresseChickenEntity)entity;
        if (entity.getPersistentData().getBoolean("mb_texture_initialized")) {
            return;
        }
        entity.getPersistentData().putBoolean("mb_texture_initialized", true);
        double r = Math.random();
        String texture = r < 0.00164 ? "bresse_chicken_pink" : (r < 0.5 ? "bresse_chicken_yellow" : "bresse_chicken");
        chicken.getEntityData().set(BresseChickenEntity.DATA_origin_texture, texture);
        chicken.setTexture(texture);
    }
}

