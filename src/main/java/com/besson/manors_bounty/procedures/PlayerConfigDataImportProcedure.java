package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class PlayerConfigDataImportProcedure {
    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        PlayerConfigDataImportProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, Entity entity) {
        PlayerConfigDataImportProcedure.execute(null, world, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
        if (entity == null) {
            return;
        }
        entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
            capability.do_fruit_effect_enable_client = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).do_fruit_effect_enable;
            capability.markSyncDirty();
        });
        if (ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).do_fruit_effect_enable) {
            entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
                capability.b_type_foods_effect_time_client = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).b_type_foods_effect_time;
                capability.c_type_foods_effect_time_client = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).c_type_foods_effect_time;
                capability.rare_b_type_foods_effect_time_client = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_b_type_foods_effect_time;
                capability.rare_c_type_foods_effect_time_client = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_c_type_foods_effect_time;
                capability.markSyncDirty();
            });
        }
    }
}

