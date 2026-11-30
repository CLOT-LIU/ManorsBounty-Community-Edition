package com.besson.manors_bounty.mixins.farmersdelight;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.zhaiji.manorsbountymachine.compat.farmersdelight.CuttingBoardRecipeCompat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.HashSet;
import java.util.Set;

/**
 * 修复附属模组 manors_bounty_machine 农夫乐事砧板兼容层的去重失效问题。
 *
 * CuttingBoardRecipeCompat 在把 farmersdelight:cutting 配方反向转换为附属砧板配方时，
 * 本应跳过输入与已有 cutting_board_single 相同的配方，但它用 Ingredient.equals() 比较；
 * Ingredient 未重写 equals（引用比较），JSON 解析出的两个输入永远不相等，导致去重失效，
 * 我们手写的FD兼容配方在附属砧板JEI分类中重复显示。
 *
 * 此处将那次 Object.equals 调用重定向为按物品内容比较，恢复作者预期的去重行为。
 */
@Mixin(value = CuttingBoardRecipeCompat.class, remap = false)
public abstract class CuttingBoardRecipeCompatMixin {

    @Redirect(
            method = "lambda$reset$0",
            at = @At(value = "INVOKE",
                    target = "Ljava/lang/Object;equals(Ljava/lang/Object;)Z",
                    remap = false),
            remap = false,
            require = 1
    )
    private static boolean manors_bounty$compareIngredientsByContent(Object self, Object other) {
        if (self instanceof Ingredient ingredient && other instanceof Ingredient otherIngredient) {
            return manors_bounty$sameIngredientContent(ingredient, otherIngredient);
        }
        return self.equals(other);
    }

    private static boolean manors_bounty$sameIngredientContent(Ingredient a, Ingredient b) {
        ItemStack[] stacksA = a.getItems();
        ItemStack[] stacksB = b.getItems();
        if (stacksA.length != stacksB.length) {
            return false;
        }
        Set<Item> itemsA = new HashSet<>();
        for (ItemStack stack : stacksA) {
            itemsA.add(stack.getItem());
        }
        for (ItemStack stack : stacksB) {
            if (!itemsA.contains(stack.getItem())) {
                return false;
            }
        }
        return true;
    }
}
