package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.procedures.BigPieTrunProcedure;
import com.besson.manors_bounty.procedures.PieEatProcedure;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;

public class CherriesPieRightClickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity.isShiftKeyDown()) {
            BigPieTrunProcedure.execute(world, x, y, z, blockstate);
        } else {
            PieEatProcedure.execute(world, x, y, z, entity);
        }
    }
}

