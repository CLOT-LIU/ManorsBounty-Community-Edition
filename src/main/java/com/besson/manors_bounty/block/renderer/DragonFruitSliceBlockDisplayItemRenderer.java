package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.DragonFruitSliceBlockDisplayItem;
import com.besson.manors_bounty.block.model.DragonFruitSliceBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class DragonFruitSliceBlockDisplayItemRenderer
extends GeoItemRenderer<DragonFruitSliceBlockDisplayItem> {
    public DragonFruitSliceBlockDisplayItemRenderer() {
        super((GeoModel)new DragonFruitSliceBlockDisplayModel());
    }

    public RenderType getRenderType(DragonFruitSliceBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

