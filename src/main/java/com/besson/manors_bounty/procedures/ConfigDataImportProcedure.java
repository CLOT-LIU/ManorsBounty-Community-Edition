package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.configuration.CommonConfigConfiguration;
import com.besson.manors_bounty.configuration.FruitsEffectConfigConfiguration;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class ConfigDataImportProcedure {
    @SubscribeEvent
    public static void onWorldLoad(LevelEvent.Load event) {
        ConfigDataImportProcedure.execute((Event)event, event.getLevel());
    }

    public static void execute(LevelAccessor world) {
        ConfigDataImportProcedure.execute(null, world);
    }

    private static void execute(@Nullable Event event, LevelAccessor world) {
        ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).fruit_tree_drop = (Double)CommonConfigConfiguration.FRUIT_TREE_DROP.get();
        ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).fruit_tree_blossom = (Double)CommonConfigConfiguration.FRUIT_TREE_BLOSSOM.get();
        ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).fruit_tree_fruit = (Double)CommonConfigConfiguration.FRUIT_TREE_FRUIT.get();
        ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).fruit_tree_leaves_fruit_chance = (Double)CommonConfigConfiguration.FRUIT_TREE_LEAVES_FRUIT_CHANCE.get();
        ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_variant_chance = (Double)CommonConfigConfiguration.RARE_VARIANT_CHANCE.get();
        ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).black_dirt_grow_truffle_chance = (Double)CommonConfigConfiguration.BLACK_DIRT_GROW_TRUFFLE_CHANCE.get();
        ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).do_fruit_effect_enable = (Boolean)FruitsEffectConfigConfiguration.DO_FRUIT_EFFECT_ENABLE.get();
        ManorsBountyModVariables.MapVariables.get(world).markSyncDirty();
        if (ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).do_fruit_effect_enable) {
            ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).b_type_foods_effect_time = (Double)FruitsEffectConfigConfiguration.B_TYPE_FOODS_EFFECT_TIME.get();
            ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).c_type_foods_effect_time = (Double)FruitsEffectConfigConfiguration.C_TYPE_FOODS_EFFECT_TIME.get();
            ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_b_type_foods_effect_time = (Double)FruitsEffectConfigConfiguration.RARE_B_TYPE_FOODS_EFFECT_TIME.get();
            ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_c_type_foods_effect_time = (Double)FruitsEffectConfigConfiguration.RARE_C_TYPE_FOODS_EFFECT_TIME.get();
            ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rutin_lemonene_max_level = (Double)FruitsEffectConfigConfiguration.RUTIN_LEMONENE_MAX_LEVEL.get();
            ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).momentary_meteor_max_amount = (Double)FruitsEffectConfigConfiguration.MOMENTARY_METEOR_MAX_AMOUNT.get();
            ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).original_evolution_amount = (Double)FruitsEffectConfigConfiguration.ORIGINAL_EVOLUTION_AMOUNT.get();
            ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).original_evolution_metamorphosis_amount = (Double)FruitsEffectConfigConfiguration.ORIGINAL_EVOLUTION_METAMORPHOSIS_AMOUNT.get();
            ManorsBountyModVariables.MapVariables.get(world).markSyncDirty();
        }
    }
}

