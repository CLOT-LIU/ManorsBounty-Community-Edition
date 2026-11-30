package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.HoundstoothInfiniteCarpetDisplayItem;
import com.besson.manors_bounty.block.model.HoundstoothInfiniteCarpetDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class HoundstoothInfiniteCarpetDisplayItemRenderer
extends GeoItemRenderer<HoundstoothInfiniteCarpetDisplayItem> {
    public HoundstoothInfiniteCarpetDisplayItemRenderer() {
        super((GeoModel)new HoundstoothInfiniteCarpetDisplayModel());
    }

    public RenderType getRenderType(HoundstoothInfiniteCarpetDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

