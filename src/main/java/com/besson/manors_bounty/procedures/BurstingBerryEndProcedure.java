package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.entity.Entity;

public class BurstingBerryEndProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
            capability.AdditionalDamageMultiplier = 1.0;
            capability.markSyncDirty();
        });
    }
}

