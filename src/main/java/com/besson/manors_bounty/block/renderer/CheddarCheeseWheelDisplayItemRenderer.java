package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.CheddarCheeseWheelDisplayItem;
import com.besson.manors_bounty.block.model.CheddarCheeseWheelDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class CheddarCheeseWheelDisplayItemRenderer
extends GeoItemRenderer<CheddarCheeseWheelDisplayItem> {
    public CheddarCheeseWheelDisplayItemRenderer() {
        super((GeoModel)new CheddarCheeseWheelDisplayModel());
    }

    public RenderType getRenderType(CheddarCheeseWheelDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

