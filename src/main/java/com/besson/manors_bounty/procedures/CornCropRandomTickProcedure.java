package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.procedures.CornCropBonemealUseProcedure;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class CornCropRandomTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
        int n;
        Property property = blockstate.getBlock().getStateDefinition().getProperty("age");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip1 = (IntegerProperty)property;
            n = (Integer)blockstate.getValue((Property)_getip1);
        } else {
            n = -1;
        }
        if (n < 2 && Math.random() < 0.33) {
            CornCropBonemealUseProcedure.execute(world, x, y, z, blockstate);
        }
    }
}

