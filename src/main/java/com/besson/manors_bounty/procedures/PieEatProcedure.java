package com.besson.manors_bounty.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;

public class PieEatProcedure {
    public static InteractionResult execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        block9: {
            block8: {
                int n;
                block7: {
                    if (entity == null) {
                        return InteractionResult.PASS;
                    }
                    if (!(entity instanceof Player)) break block7;
                    Player _plr = (Player)entity;
                    if (_plr.getAbilities().instabuild) break block8;
                }
                if (entity instanceof Player) {
                    Player _plr = (Player)entity;
                    n = _plr.getFoodData().getFoodLevel();
                } else {
                    n = 0;
                }
                if (n >= 20) break block9;
            }
            if (entity instanceof Player) {
                Player player = (Player)entity;
                player.getFoodData().eat(8, 0.3f);
            }
            world.destroyBlock(BlockPos.containing((double)x, (double)y, (double)z), false);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}

