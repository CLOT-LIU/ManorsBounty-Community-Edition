package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.level.LevelAccessor;

public class DoFruitEffectEnableCheckProcedure {
    public static boolean execute(LevelAccessor world) {
        return ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).do_fruit_effect_enable;
    }
}

