package com.besson.manors_bounty.recipes.brewing;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import com.besson.manors_bounty.init.ItemsPlain;
import com.besson.manors_bounty.init.BlocksPart5;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class LavenderEssentialOilBrewingRecipeBrewingRecipe
implements IBrewingRecipe {
    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> BrewingRecipeRegistry.addRecipe((IBrewingRecipe)new LavenderEssentialOilBrewingRecipeBrewingRecipe()));
    }

    public boolean isInput(ItemStack input) {
        return Ingredient.of((ItemStack[])new ItemStack[]{new ItemStack((ItemLike)ItemsPlain.DEFORMED_GLASS_BOTTLE.get())}).test(input);
    }

    public boolean isIngredient(ItemStack ingredient) {
        return Ingredient.of((ItemStack[])new ItemStack[]{new ItemStack((ItemLike)BlocksPart5.LAVENDER.get())}).test(ingredient);
    }

    public ItemStack getOutput(ItemStack input, ItemStack ingredient) {
        if (this.isInput(input) && this.isIngredient(ingredient)) {
            return new ItemStack((ItemLike)ItemsPlain.LAVENDER_ESSENTIAL_OIL.get());
        }
        return ItemStack.EMPTY;
    }
}

