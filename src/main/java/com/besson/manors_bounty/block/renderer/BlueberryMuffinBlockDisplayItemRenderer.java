package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.BlueberryMuffinBlockDisplayItem;
import com.besson.manors_bounty.block.model.BlueberryMuffinBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class BlueberryMuffinBlockDisplayItemRenderer
extends GeoItemRenderer<BlueberryMuffinBlockDisplayItem> {
    public BlueberryMuffinBlockDisplayItemRenderer() {
        super((GeoModel)new BlueberryMuffinBlockDisplayModel());
    }

    public RenderType getRenderType(BlueberryMuffinBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

