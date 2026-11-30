package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.ShirazCarpetDisplayItem;
import com.besson.manors_bounty.block.model.ShirazCarpetDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class ShirazCarpetDisplayItemRenderer
extends GeoItemRenderer<ShirazCarpetDisplayItem> {
    public ShirazCarpetDisplayItemRenderer() {
        super((GeoModel)new ShirazCarpetDisplayModel());
    }

    public RenderType getRenderType(ShirazCarpetDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

