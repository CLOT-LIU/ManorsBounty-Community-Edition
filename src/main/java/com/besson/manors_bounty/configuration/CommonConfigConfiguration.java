package com.besson.manors_bounty.configuration;

import net.minecraftforge.common.ForgeConfigSpec;

public class CommonConfigConfiguration {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.ConfigValue<Double> FRUIT_TREE_DROP;
    public static final ForgeConfigSpec.ConfigValue<Double> FRUIT_TREE_BLOSSOM;
    public static final ForgeConfigSpec.ConfigValue<Double> FRUIT_TREE_FRUIT;
    public static final ForgeConfigSpec.ConfigValue<Double> FRUIT_TREE_LEAVES_FRUIT_CHANCE;
    public static final ForgeConfigSpec.ConfigValue<Double> RARE_VARIANT_CHANCE;
    public static final ForgeConfigSpec.ConfigValue<Double> BLACK_DIRT_GROW_TRUFFLE_CHANCE;
    public static final ForgeConfigSpec.ConfigValue<Boolean> VIOLET_BLUE_PLAINS;
    public static final ForgeConfigSpec.ConfigValue<Boolean> MEDITERRANEAN_PLAIN;

    static {
        BUILDER.push("fruit_tree_common");
        FRUIT_TREE_DROP = BUILDER.comment("The probability of fruit tree leaves falling off when receiving a Random Tick").define("fruit_tree_drop", 0.25);
        FRUIT_TREE_BLOSSOM = BUILDER.comment("The probability of the leaves of fruit trees blooming upon receiving a Random Tick").define("fruit_tree_blossom", 0.3);
        FRUIT_TREE_FRUIT = BUILDER.comment("The probability of fruit tree leaves receiving Random Tick results").define("fruit_tree_fruit", 0.025);
        FRUIT_TREE_LEAVES_FRUIT_CHANCE = BUILDER.comment("The probability that leaves will bloom and bear fruit.").define("fruit_tree_leaves_fruit_chance", 0.4);
        RARE_VARIANT_CHANCE = BUILDER.comment("The probability of crops growing rare variant individuals.").define("rare_variant_chance", 0.005);
        BLACK_DIRT_GROW_TRUFFLE_CHANCE = BUILDER.comment("The possibility of black dirt growing truffles under Scotpine trees.").define("black_dirt_grow_truffle_chance", 0.035);
        BUILDER.pop();
        BUILDER.push("biome_enable");
        VIOLET_BLUE_PLAINS = BUILDER.comment("enable Violet Blue Plains").define("violet_blue_plains", true);
        MEDITERRANEAN_PLAIN = BUILDER.comment("enable Mediterranean Plain").define("mediterranean_plain", true);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}

