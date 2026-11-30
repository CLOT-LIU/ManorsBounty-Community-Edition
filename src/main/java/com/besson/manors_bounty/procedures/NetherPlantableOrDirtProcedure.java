package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.procedures.DownNormalDirtCheckProcedure;
import com.besson.manors_bounty.procedures.NetherPlantableProcedure;
import net.minecraft.world.level.LevelAccessor;

public class NetherPlantableOrDirtProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return DownNormalDirtCheckProcedure.execute(world, x, y, z) || NetherPlantableProcedure.execute(world, x, y, z);
    }
}

