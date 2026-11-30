package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

public class SuspiciousOreDestroyedByPlayerProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        block6: {
            block7: {
                LivingEntity _livEnt;
                LivingEntity _livEnt0;
                if (entity == null) {
                    return;
                }
                if (!(entity instanceof LivingEntity) || !(_livEnt0 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.GEM_EXCAVATION.get())) break block6;
                double d = Math.random();
                int n = entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.GEM_EXCAVATION.get()) ? _livEnt.getEffect((MobEffect)ManorsBountyModMobEffects.GEM_EXCAVATION.get()).getAmplifier() : 0;
                if (!(d < (double)(n + 1) * 0.085)) break block6;
                if (!(entity instanceof Player)) break block7;
                Player _plr = (Player)entity;
                if (_plr.getAbilities().instabuild) break block6;
            }
            if (!world.isClientSide() && world.getServer() != null) {
                BlockPos _bpLootTblWorld = BlockPos.containing((double)(x + 0.5), (double)y, (double)(z + 0.5));
                for (ItemStack itemstackiterator : world.getServer().getLootData().getLootTable(ResourceLocation.parse("manors_bounty:blocks/suspicious_ore_extra_reward")).getRandomItems(new LootParams.Builder((ServerLevel)world).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf((Vec3i)_bpLootTblWorld)).withParameter(LootContextParams.BLOCK_STATE, world.getBlockState(_bpLootTblWorld)).withOptionalParameter(LootContextParams.BLOCK_ENTITY, world.getBlockEntity(_bpLootTblWorld)).create(LootContextParamSets.EMPTY))) {
                    if (!(world instanceof ServerLevel)) continue;
                    ServerLevel _level = (ServerLevel)world;
                    ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, itemstackiterator);
                    entityToSpawn.setPickUpDelay(10);
                    _level.addFreshEntity(entityToSpawn);
                }
            }
        }
    }
}

