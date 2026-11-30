package com.besson.manors_bounty.procedures;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class VineStakeBonemealCheckProcedure {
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
        if (n != 1) {
            int n2;
            property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
            if (property instanceof IntegerProperty) {
                IntegerProperty _getip3 = (IntegerProperty)property;
                n2 = (Integer)blockstate.getValue((Property)_getip3);
            } else {
                n2 = -1;
            }
            if (n2 != 3) {
                property = blockstate.getBlock().getStateDefinition().getProperty("blockstate");
                if (!(property instanceof IntegerProperty)) return false;
                IntegerProperty _getip5 = (IntegerProperty)property;
                int n3 = (Integer)blockstate.getValue((Property)_getip5);
                if (n3 != 5) return false;
            }
        }
        if (!((property = blockstate.getBlock().getStateDefinition().getProperty("age")) instanceof IntegerProperty)) return true;
        IntegerProperty _getip7 = (IntegerProperty)property;
        int n4 = (Integer)blockstate.getValue((Property)_getip7);
        if (n4 >= 7) return false;
        return true;
    }
}

