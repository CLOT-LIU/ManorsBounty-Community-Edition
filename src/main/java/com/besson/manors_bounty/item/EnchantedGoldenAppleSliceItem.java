package com.besson.manors_bounty.item;

import java.util.List;
import com.besson.manors_bounty.procedures.GoldenAppleSliceTipsProcedure;
import com.besson.manors_bounty.procedures.GoldenAppleSliceUsingProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class EnchantedGoldenAppleSliceItem
extends Item {
    public EnchantedGoldenAppleSliceItem() {
        super(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder().nutrition(2).saturationMod(1.2f).alwaysEat().build()));
    }

    @OnlyIn(value=Dist.CLIENT)
    public boolean isFoil(ItemStack itemstack) {
        return true;
    }

    public void appendHoverText(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, level, list, flag);
        Entity entity = itemstack.getEntityRepresentation();
        String hoverText = GoldenAppleSliceTipsProcedure.execute(itemstack);
        if (hoverText != null) {
            for (String line : hoverText.split("\n")) {
                list.add((Component)Component.literal((String)line));
            }
        }
    }

    public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
        ItemStack retval = super.finishUsingItem(itemstack, world, entity);
        double x = entity.getX();
        double y = entity.getY();
        double z = entity.getZ();
        GoldenAppleSliceUsingProcedure.execute(entity, itemstack);
        return retval;
    }
}

