package com.besson.manors_bounty.compat.jade;

import com.besson.manors_bounty.entity.BresseChickenEntity;
import com.besson.manors_bounty.entity.MallardDuckEntity;
import com.besson.manors_bounty.entity.TurkeyEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum ChickenEggComponentProvider implements IEntityComponentProvider, IServerDataProvider<EntityAccessor> {
    INSTANCE;

    private static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath("manors_bounty", "chicken_egg_timer");
    private static final int SEARCH_START_THRESHOLD = 2700;

    @Override
    public void appendTooltip(ITooltip tooltip, EntityAccessor accessor, IPluginConfig config) {
        CompoundTag data = accessor.getServerData();
        if (!data.contains("eggTime")) {
            return;
        }
        int eggTime = data.getInt("eggTime");
        boolean isBaby = data.getBoolean("isBaby");
        if (isBaby) {
            return;
        }
        int seconds = eggTime / 20;
        tooltip.add(Component.translatable("tips.manors_bounty.egg_timer").withStyle(ChatFormatting.GRAY).append(Component.translatable("tips.manors_bounty.second", seconds).withStyle(ChatFormatting.WHITE)));
        if (eggTime <= SEARCH_START_THRESHOLD) {
            tooltip.add(Component.translatable("tips.manors_bounty.egg_soon").withStyle(ChatFormatting.GOLD));
        }
    }

    @Override
    public void appendServerData(CompoundTag data, EntityAccessor accessor) {
        Entity entity = accessor.getEntity();
        if (entity instanceof BresseChickenEntity chicken) {
            data.putInt("eggTime", chicken.getEntityData().get(BresseChickenEntity.DATA_EggLayTime));
            data.putBoolean("isBaby", chicken.isBaby());
        } else if (entity instanceof MallardDuckEntity duck) {
            data.putInt("eggTime", duck.getEntityData().get(MallardDuckEntity.DATA_EggLayTime));
            data.putBoolean("isBaby", duck.isBaby());
        } else if (entity instanceof TurkeyEntity turkey) {
            data.putInt("eggTime", turkey.getEntityData().get(TurkeyEntity.DATA_EggLayTime));
            data.putBoolean("isBaby", turkey.isBaby());
        }
    }

    @Override
    public ResourceLocation getUid() {
        return UID;
    }
}
