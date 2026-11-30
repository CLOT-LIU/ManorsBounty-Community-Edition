package com.besson.manors_bounty.init;

import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.recipe.vanilla.IJeiBrewingRecipe;
import mezz.jei.api.recipe.vanilla.IVanillaRecipeFactory;
import mezz.jei.api.registration.IRecipeRegistration;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

@JeiPlugin
public class ManorsBountyModBrewingRecipes
implements IModPlugin {
    public ResourceLocation getPluginUid() {
        return ResourceLocation.parse("manors_bounty:brewing_recipes");
    }

    public void registerRecipes(IRecipeRegistration registration) {
        IVanillaRecipeFactory factory = registration.getVanillaRecipeFactory();
        ArrayList<IJeiBrewingRecipe> brewingRecipes = new ArrayList<IJeiBrewingRecipe>();
        ItemStack potion = new ItemStack((ItemLike)Items.POTION);
        ItemStack potion2 = new ItemStack((ItemLike)Items.POTION);
        ArrayList<ItemStack> ingredientStack = new ArrayList<ItemStack>();
        ArrayList<ItemStack> inputStack = new ArrayList<ItemStack>();
        ingredientStack.add(new ItemStack((ItemLike)ManorsBountyModBlocks.ORANGE_BLOSSOM.get()));
        inputStack.add(new ItemStack((ItemLike)ManorsBountyModItems.BOTTLED_WATER.get()));
        brewingRecipes.add(factory.createBrewingRecipe(List.copyOf(ingredientStack), List.copyOf(inputStack), new ItemStack((ItemLike)ManorsBountyModItems.ORANGE_BLOSSOM_WATER.get())));
        inputStack.clear();
        ingredientStack.clear();
        ingredientStack.add(new ItemStack((ItemLike)ManorsBountyModBlocks.ROSE.get()));
        inputStack.add(new ItemStack((ItemLike)ManorsBountyModItems.BOTTLED_WATER.get()));
        brewingRecipes.add(factory.createBrewingRecipe(List.copyOf(ingredientStack), List.copyOf(inputStack), new ItemStack((ItemLike)ManorsBountyModItems.ROSA_WATER.get())));
        inputStack.clear();
        ingredientStack.clear();
        ingredientStack.add(new ItemStack((ItemLike)ManorsBountyModBlocks.LAVENDER.get()));
        inputStack.add(new ItemStack((ItemLike)ManorsBountyModItems.DEFORMED_GLASS_BOTTLE.get()));
        brewingRecipes.add(factory.createBrewingRecipe(List.copyOf(ingredientStack), List.copyOf(inputStack), new ItemStack((ItemLike)ManorsBountyModItems.LAVENDER_ESSENTIAL_OIL.get())));
        inputStack.clear();
        ingredientStack.clear();
        registration.addRecipes(RecipeTypes.BREWING, brewingRecipes);
    }
}

