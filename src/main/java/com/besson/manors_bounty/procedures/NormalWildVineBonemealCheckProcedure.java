package com.besson.manors_bounty.procedures;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class NormalWildVineBonemealCheckProcedure {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean execute(BlockState blockstate) {
        int n;
        Property property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
        if (property instanceof IntegerProperty) {
            IntegerProperty _getip1 = (IntegerProperty)property;
            n = (Integer)blockstate.getValue((Property)_getip1);
        } else {
            n = -1;
        }
        if (n == 0) return true;
        property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
        if (!(property instanceof IntegerProperty)) return false;
        IntegerProperty _getip3 = (IntegerProperty)property;
        int n2 = (Integer)blockstate.getValue((Property)_getip3);
        if (n2 != 2) return false;
        return true;
    }
}

