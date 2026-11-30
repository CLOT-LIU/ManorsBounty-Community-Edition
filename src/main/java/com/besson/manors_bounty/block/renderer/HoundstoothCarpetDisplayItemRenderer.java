package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.HoundstoothCarpetDisplayItem;
import com.besson.manors_bounty.block.model.HoundstoothCarpetDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class HoundstoothCarpetDisplayItemRenderer
extends GeoItemRenderer<HoundstoothCarpetDisplayItem> {
    public HoundstoothCarpetDisplayItemRenderer() {
        super((GeoModel)new HoundstoothCarpetDisplayModel());
    }

    public RenderType getRenderType(HoundstoothCarpetDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

