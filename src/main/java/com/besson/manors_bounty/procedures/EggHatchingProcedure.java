package com.besson.manors_bounty.procedures;

import java.util.HashMap;
import java.util.Map;
import com.besson.manors_bounty.init.ManorsBountyModEntities;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.ForgeRegistries;

public class EggHatchingProcedure {
    private static final Map<Item, EntityType<?>> EGG_TO_ENTITY = new HashMap();
    private static final Map<Item, Integer> EGG_TO_AGE = new HashMap<Item, Integer>();

    public static void execute(LevelAccessor world, double x, double y, double z, double hatchX, double hatchZ, String eggType) {
        if (eggType == null || !(world instanceof ServerLevel)) {
            return;
        }
        ServerLevel serverLevel = (ServerLevel)world;
        Item eggItem = (Item)ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(eggType));
        if (eggItem == null) {
            eggItem = Items.EGG;
        }
        EntityType entityType = EGG_TO_ENTITY.getOrDefault(eggItem, EntityType.CHICKEN);
        int babyAge = EGG_TO_AGE.getOrDefault(eggItem, -24000);
        BlockPos spawnPos = BlockPos.containing((double)(x + hatchX), (double)(y + 1.05), (double)(z + hatchZ));
        EggHatchingProcedure.spawnEntity(serverLevel, spawnPos, entityType, babyAge);
        EggHatchingProcedure.spawnParticles(serverLevel, x + hatchX, y + 1.05, z + hatchZ, eggItem);
    }

    private static void spawnEntity(ServerLevel level, BlockPos pos, EntityType<?> type, int babyAge) {
        Entity entity = type.create(level, null, null, pos, MobSpawnType.MOB_SUMMONED, false, false);
        if (entity == null) {
            return;
        }
        entity.setYRot(level.getRandom().nextFloat() * 360.0f);
        if (entity instanceof AgeableMob) {
            AgeableMob ageable = (AgeableMob)entity;
            ageable.setAge(babyAge);
        }
        level.addFreshEntity(entity);
    }

    private static void spawnParticles(ServerLevel level, double x, double y, double z, Item eggItem) {
        level.sendParticles((ParticleOptions)new ItemParticleOption(ParticleTypes.ITEM, new ItemStack((ItemLike)eggItem)), x, y, z, 5, 0.1, -0.1, 0.1, 0.05);
    }

    static {
        EGG_TO_ENTITY.put((Item)ManorsBountyModItems.BRESSE_CHICKEN_EGG.get(), (EntityType)ManorsBountyModEntities.BRESSE_CHICKEN.get());
        EGG_TO_ENTITY.put((Item)ManorsBountyModItems.MALLARD_DUCK_EGG.get(), (EntityType)ManorsBountyModEntities.MALLARD_DUCK.get());
        EGG_TO_ENTITY.put((Item)ManorsBountyModItems.TURKEY_EGG.get(), (EntityType)ManorsBountyModEntities.TURKEY.get());
        EGG_TO_ENTITY.put(Blocks.TURTLE_EGG.asItem(), EntityType.TURTLE);
        EGG_TO_ENTITY.put(Blocks.SNIFFER_EGG.asItem(), EntityType.SNIFFER);
        EGG_TO_ENTITY.put(Items.EGG, EntityType.CHICKEN);
        EGG_TO_AGE.put(Blocks.SNIFFER_EGG.asItem(), -54000);
        EGG_TO_AGE.put(Blocks.TURTLE_EGG.asItem(), -24000);
        EGG_TO_AGE.put(Items.EGG, -24000);
        EGG_TO_AGE.put((Item)ManorsBountyModItems.BRESSE_CHICKEN_EGG.get(), -24000);
        EGG_TO_AGE.put((Item)ManorsBountyModItems.MALLARD_DUCK_EGG.get(), -24000);
        EGG_TO_AGE.put((Item)ManorsBountyModItems.TURKEY_EGG.get(), -24000);
    }
}

