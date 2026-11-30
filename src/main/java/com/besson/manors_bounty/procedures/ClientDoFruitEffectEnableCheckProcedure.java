package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.util.NonNullSupplier;

public class ClientDoFruitEffectEnableCheckProcedure {
    public static boolean execute(Entity entity) {
        if (entity == null) {
            return false;
        }
        return ((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).do_fruit_effect_enable_client;
    }
}

