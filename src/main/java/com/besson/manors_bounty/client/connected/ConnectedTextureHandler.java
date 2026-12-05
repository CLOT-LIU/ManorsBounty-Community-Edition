package com.besson.manors_bounty.client.connected;

import com.mojang.logging.LogUtils;
import java.util.Map;
import com.besson.manors_bounty.client.connected.CTModel;
import com.besson.manors_bounty.client.connected.CTSpriteShiftEntry;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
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
import org.slf4j.Logger;
import com.besson.manors_bounty.init.BlocksPart2;
import com.besson.manors_bounty.init.BlocksPart3;

@Mod.EventBusSubscriber(value={Dist.CLIENT}, bus=Mod.EventBusSubscriber.Bus.MOD)
public class ConnectedTextureHandler {
    private static final Logger LOGGER = LogUtils.getLogger();
    public static final CTSpriteShiftEntry SNOW_GLASS_CT = ConnectedTextureHandler.createShift("snow_glass", "snow_glass_connected");
    public static final CTSpriteShiftEntry LAVENDER_GLASS_CT = ConnectedTextureHandler.createShift("lavender_glass", "lavender_glass_connected");
    public static final CTSpriteShiftEntry TURQUOISE_GLASS_CT = ConnectedTextureHandler.createShift("turquoise_glass", "turquoise_glass_connected");

    private static CTSpriteShiftEntry createShift(String original, String target) {
        CTSpriteShiftEntry entry = new CTSpriteShiftEntry(8);
        entry.set(ResourceLocation.fromNamespaceAndPath("manors_bounty", "block/" + original), ResourceLocation.fromNamespaceAndPath("manors_bounty", "block/" + target));
        return entry;
    }

    @SubscribeEvent
    public static void onModelBake(ModelEvent.ModifyBakingResult event) {
        Map models = event.getModels();
        int count = 0;
        count += ConnectedTextureHandler.swapModel(models, (Block)BlocksPart2.SNOW_GLASS.get(), SNOW_GLASS_CT, false);
        count += ConnectedTextureHandler.swapModel(models, (Block)BlocksPart2.SNOW_GLASS_PANE.get(), SNOW_GLASS_CT, true);
        count += ConnectedTextureHandler.swapModel(models, (Block)BlocksPart3.LAVENDER_GLASS.get(), LAVENDER_GLASS_CT, false);
        count += ConnectedTextureHandler.swapModel(models, (Block)BlocksPart3.LAVENDER_GLASS_PANE.get(), LAVENDER_GLASS_CT, true);
        count += ConnectedTextureHandler.swapModel(models, (Block)BlocksPart3.TURQUOISE_GLASS.get(), TURQUOISE_GLASS_CT, false);
        LOGGER.info("[CT] Swapped {} models total", (count += ConnectedTextureHandler.swapModel(models, (Block)BlocksPart3.TURQUOISE_GLASSPANE.get(), TURQUOISE_GLASS_CT, true)));
    }

    private static int swapModel(Map<ResourceLocation, BakedModel> models, Block block, CTSpriteShiftEntry shift, boolean isPane) {
        int swapped = 0;
        ResourceLocation blockRL = ForgeRegistries.BLOCKS.getKey(block);
        if (blockRL == null) {
            return 0;
        }
        for (BlockState state : block.getStateDefinition().getPossibleStates()) {
            ModelResourceLocation mrl = BlockModelShaper.stateToModelLocation((ResourceLocation)blockRL, (BlockState)state);
            BakedModel original = models.get(mrl);
            if (original == null) continue;
            models.put((ResourceLocation)mrl, (BakedModel)new CTModel(original, shift, block, isPane));
            ++swapped;
        }
        return swapped;
    }
}

