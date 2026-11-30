package com.besson.manors_bounty.configuration;

import net.minecraftforge.common.ForgeConfigSpec;

public class FruitsEffectConfigConfiguration {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.ConfigValue<Boolean> DO_FRUIT_EFFECT_ENABLE;
    public static final ForgeConfigSpec.ConfigValue<Double> B_TYPE_FOODS_EFFECT_TIME;
    public static final ForgeConfigSpec.ConfigValue<Double> C_TYPE_FOODS_EFFECT_TIME;
    public static final ForgeConfigSpec.ConfigValue<Double> RARE_B_TYPE_FOODS_EFFECT_TIME;
    public static final ForgeConfigSpec.ConfigValue<Double> RARE_C_TYPE_FOODS_EFFECT_TIME;
    public static final ForgeConfigSpec.ConfigValue<Double> RUTIN_LEMONENE_MAX_LEVEL;
    public static final ForgeConfigSpec.ConfigValue<Double> MOMENTARY_METEOR_MAX_AMOUNT;
    public static final ForgeConfigSpec.ConfigValue<Double> ORIGINAL_EVOLUTION_AMOUNT;
    public static final ForgeConfigSpec.ConfigValue<Double> ORIGINAL_EVOLUTION_METAMORPHOSIS_AMOUNT;

    static {
        BUILDER.push("do_fruit_effect_enable");
        DO_FRUIT_EFFECT_ENABLE = BUILDER.comment("Whether to enable the effect gameplay of fruit foods.").define("do_fruit_effect_enable", true);
        BUILDER.pop();
        BUILDER.push("fruit_effect_config");
        BUILDER.push("bTypeFoods");
        B_TYPE_FOODS_EFFECT_TIME = BUILDER.comment("It must be divisible by 1200 (1200 tick=1 minute).").define("b_type_foods_effect_time", 14400.0);
        BUILDER.pop();
        BUILDER.push("cTypeFoods");
        C_TYPE_FOODS_EFFECT_TIME = BUILDER.comment("It must be divisible by 1200 (1200 tick=1 minute).").define("c_type_foods_effect_time", 7200.0);
        BUILDER.pop();
        BUILDER.push("rareTypeFoods");
        RARE_B_TYPE_FOODS_EFFECT_TIME = BUILDER.comment("It must be divisible by 1200 (1200 tick=1 minute).").define("rare_b_type_foods_effect_time", 21600.0);
        RARE_C_TYPE_FOODS_EFFECT_TIME = BUILDER.comment("It must be divisible by 1200 (1200 tick=1 minute).").define("rare_c_type_foods_effect_time", 10800.0);
        BUILDER.pop();
        BUILDER.pop();
        BUILDER.push("fruit_effect_amount_config");
        BUILDER.push("RutinLemoneneConfig");
        RUTIN_LEMONENE_MAX_LEVEL = BUILDER.comment("rutin_lemonene_max_level").define("rutin_lemonene_max_level", 60.0);
        BUILDER.pop();
        BUILDER.push("MomentaryMeteorConfig");
        MOMENTARY_METEOR_MAX_AMOUNT = BUILDER.comment("momentary_meteor_max_amount").define("momentary_meteor_max_amount", 100.0);
        BUILDER.pop();
        BUILDER.push("OriginalEvolutionConfig");
        ORIGINAL_EVOLUTION_AMOUNT = BUILDER.comment("original_evolution_amount").define("original_evolution_amount", 0.05);
        ORIGINAL_EVOLUTION_METAMORPHOSIS_AMOUNT = BUILDER.comment("original_evolution_metamorphosis_amount").define("original_evolution_metamorphosis_amount", 0.08);
        BUILDER.pop();
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}

