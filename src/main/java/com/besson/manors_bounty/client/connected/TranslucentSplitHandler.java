package com.besson.manors_bounty.client.connected;

import java.util.List;
import java.util.Map;
import com.besson.manors_bounty.client.connected.TranslucentSplitModel;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid="manors_bounty", bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class TranslucentSplitHandler {
    private static final List<String> SPLIT_BLOCKS = List.of(new String[]{"apple_juice_block", "apricot_kernel_tofu_block", "avocado_shake_block", "banana_shake_block", "bellini_base_block", "blueberry_yogurt_block", "bubble_tea_block", "clover_club_block", "coconut_milk_block", "coffee_jelly_block", "colorful_fruit_parfait_block", "daiquiri_block", "deformed_wine_bottle_block", "eton_mess_block", "frutas_con_chamoy_block", "glass_of_absinthe_block", "glass_of_beer_block", "glass_of_brandy_block", "glass_of_champagne_block", "glass_of_creme_de_cassis_block", "glass_of_gin_block", "glass_of_kvass_block", "glass_of_red_wine_block", "glass_of_rum_block", "glass_of_starfruit_wine_block", "glass_of_vodka_block", "glass_of_whiskey_block", "glass_of_white_wine_block", "grape_juice_block", "grapefruit_juice_block", "grimace_shake_block", "hk_milk_tea_block", "hurricane_cocktail_block", "irish_coffee_block", "kir_royal_block", "kiwifruit_juice_block", "lemonade_block", "mango_juice_block", "mango_pudding_block", "mangonada_block", "marmalade_block", "martini_block", "masala_chai_block", "mediterranean_sundae_block", "melon_soda_block", "nata_de_coco_milk_tea_block", "orange_juice_block", "pear_with_rock_sugar_block", "pina_colada_block", "pineapple_juice_block", "plum_juice_block", "pomegranate_juice_block", "punch_bowl_block", "risalamande_block", "strawberry_shake_block", "thai_tea_block", "watermelon_juice_block", "watergate_salad_block", "yeung_zhi_gum_lo_block"});

    @SubscribeEvent
    public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
        Map models = event.getModels();
        for (String blockId : SPLIT_BLOCKS) {
            ResourceLocation blockRL = ResourceLocation.fromNamespaceAndPath("manors_bounty", blockId);
            Block block = (Block)ForgeRegistries.BLOCKS.getValue(blockRL);
            if (block == null) continue;
            for (BlockState state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation mrl = BlockModelShaper.stateToModelLocation((ResourceLocation)blockRL, (BlockState)state);
                BakedModel original = (BakedModel)models.get(mrl);
                if (original == null) continue;
                models.put(mrl, new TranslucentSplitModel(original));
            }
        }
    }
}

