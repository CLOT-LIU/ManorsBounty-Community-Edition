package com.besson.manors_bounty.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.besson.manors_bounty.init.ManorsBountyModBiomes;
import net.minecraft.core.Holder;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={NoiseGeneratorSettings.class})
public class NoiseGeneratorSettingsMixin
implements ManorsBountyModBiomes.ManorsBountyModNoiseGeneratorSettings {
    @Unique
    private Holder<DimensionType> manors_bounty_dimensionTypeReference;

    // remap=false + 双候选名：开发环境是 mojmap 名 surfaceRule，正式版 SRG 环境是 f_188871_
    // （record 访问器与字段同名）。MixinExtras 注解不进 mixin AP 的 refmap，只能这样兼容两侧。
    @WrapMethod(method={"surfaceRule", "f_188871_"}, remap=false)
    public SurfaceRules.RuleSource surfaceRule(Operation<SurfaceRules.RuleSource> original) {
        SurfaceRules.RuleSource retval = (SurfaceRules.RuleSource)original.call(new Object[0]);
        if (this.manors_bounty_dimensionTypeReference != null) {
            retval = ManorsBountyModBiomes.adaptSurfaceRule(retval, this.manors_bounty_dimensionTypeReference);
        }
        return retval;
    }

    @Override
    public void setmanors_bountyDimensionTypeReference(Holder<DimensionType> dimensionType) {
        this.manors_bounty_dimensionTypeReference = dimensionType;
    }
}

