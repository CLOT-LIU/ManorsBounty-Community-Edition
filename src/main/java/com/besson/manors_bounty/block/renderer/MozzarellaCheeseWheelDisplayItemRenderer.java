package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.MozzarellaCheeseWheelDisplayItem;
import com.besson.manors_bounty.block.model.MozzarellaCheeseWheelDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class MozzarellaCheeseWheelDisplayItemRenderer
extends GeoItemRenderer<MozzarellaCheeseWheelDisplayItem> {
    public MozzarellaCheeseWheelDisplayItemRenderer() {
        super((GeoModel)new MozzarellaCheeseWheelDisplayModel());
    }

    public RenderType getRenderType(MozzarellaCheeseWheelDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

