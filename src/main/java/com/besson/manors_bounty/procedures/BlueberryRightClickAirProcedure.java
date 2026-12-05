package com.besson.manors_bounty.procedures;

import java.util.Comparator;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import com.besson.manors_bounty.init.ItemsPlain;

public class BlueberryRightClickAirProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        block16: {
            block18: {
                ItemStack itemStack;
                block17: {
                    ItemStack itemStack2;
                    ItemStack itemStack3;
                    ItemStack itemStack4;
                    if (entity == null) {
                        return;
                    }
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        itemStack4 = _livEnt.getMainHandItem();
                    } else {
                        itemStack4 = ItemStack.EMPTY;
                    }
                    if (itemStack4.getItem() != ItemsPlain.BLUEBERRY.get()) break block16;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        itemStack3 = _livEnt.getMainHandItem();
                    } else {
                        itemStack3 = ItemStack.EMPTY;
                    }
                    if (itemStack3.getDisplayName().getString().equals("[Electric Blueberry]")) break block17;
                    if (entity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)entity;
                        itemStack2 = _livEnt.getMainHandItem();
                    } else {
                        itemStack2 = ItemStack.EMPTY;
                    }
                    if (!itemStack2.getDisplayName().getString().equals("[\u7535\u51fb\u84dd\u8393]")) break block16;
                }
                if (world.getEntitiesOfClass(Zombie.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(8.0), e -> true).isEmpty()) break block16;
                if (!(entity instanceof Player)) break block18;
                Player _plrCldCheck8 = (Player)entity;
                ItemCooldowns itemCooldowns = _plrCldCheck8.getCooldowns();
                if (entity instanceof LivingEntity) {
                    LivingEntity _livEnt = (LivingEntity)entity;
                    itemStack = _livEnt.getMainHandItem();
                } else {
                    itemStack = ItemStack.EMPTY;
                }
                if (itemCooldowns.isOnCooldown(itemStack.getItem())) break block16;
            }
            if (world instanceof ServerLevel) {
                ServerLevel _level = (ServerLevel)world;
                LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create((Level)_level);
                entityToSpawn.moveTo(Vec3.atBottomCenterOf((Vec3i)BlockPos.containing((double)BlueberryRightClickAirProcedure.findEntityInWorldRange(world, Zombie.class, x, y, z, 16.0).getX(), (double)BlueberryRightClickAirProcedure.findEntityInWorldRange(world, Zombie.class, x, y, z, 16.0).getY(), (double)BlueberryRightClickAirProcedure.findEntityInWorldRange(world, Zombie.class, x, y, z, 16.0).getZ())));
                entityToSpawn.setVisualOnly(true);
                _level.addFreshEntity(entityToSpawn);
            }
            BlueberryRightClickAirProcedure.findEntityInWorldRange(world, Zombie.class, x, y, z, 16.0).hurt(new DamageSource((Holder)world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.LIGHTNING_BOLT)), 5000.0f);
            if (entity instanceof Player) {
                ItemStack itemStack;
                Player _player = (Player)entity;
                ItemCooldowns itemCooldowns = _player.getCooldowns();
                if (entity instanceof LivingEntity) {
                    LivingEntity _livEnt = (LivingEntity)entity;
                    itemStack = _livEnt.getMainHandItem();
                } else {
                    itemStack = ItemStack.EMPTY;
                }
                itemCooldowns.addCooldown(itemStack.getItem(), 240);
            }
        }
    }

    private static Entity findEntityInWorldRange(LevelAccessor world, Class<? extends Entity> clazz, double x, double y, double z, double range) {
        return world.getEntitiesOfClass(clazz, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)range, (double)range, (double)range), e -> true).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(x, y, z))).findFirst().orElse(null);
    }
}

