package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.EmmentalCheeseWheelDisplayItem;
import com.besson.manors_bounty.block.model.EmmentalCheeseWheelDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class EmmentalCheeseWheelDisplayItemRenderer
extends GeoItemRenderer<EmmentalCheeseWheelDisplayItem> {
    public EmmentalCheeseWheelDisplayItemRenderer() {
        super((GeoModel)new EmmentalCheeseWheelDisplayModel());
    }

    public RenderType getRenderType(EmmentalCheeseWheelDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

