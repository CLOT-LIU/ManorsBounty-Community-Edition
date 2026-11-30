package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.RosaSaladBlockDisplayItem;
import com.besson.manors_bounty.block.model.RosaSaladBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class RosaSaladBlockDisplayItemRenderer
extends GeoItemRenderer<RosaSaladBlockDisplayItem> {
    public RosaSaladBlockDisplayItemRenderer() {
        super((GeoModel)new RosaSaladBlockDisplayModel());
    }

    public RenderType getRenderType(RosaSaladBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

