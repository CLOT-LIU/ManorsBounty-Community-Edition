package com.besson.manors_bounty.mixins.farmersdelight;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import vectorwing.farmersdelight.common.crafting.CuttingBoardRecipe;

/**
 * 放宽农夫乐事切菜配方的产物种类上限（原版限制4种），
 * 使庄园富饶的5产物切配配方（鸡/鸭分解）同样能在农夫乐事砧板上使用。
 * 注入点经反编译确认：1.2.8与1.3.4的fromJson中均仅有一处iconst_4校验。
 */
@Mixin(value = CuttingBoardRecipe.Serializer.class, remap = false)
public abstract class CuttingBoardSerializerMixin {

    @ModifyConstant(method = "fromJson", constant = @Constant(intValue = 4), remap = false, require = 1)
    private int manors_bounty$raiseMaxUniqueResults(int original) {
        return 16;
    }
}
