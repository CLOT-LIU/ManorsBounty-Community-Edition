package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.BananaBunchDisplayItem;
import com.besson.manors_bounty.block.model.BananaBunchDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class BananaBunchDisplayItemRenderer
extends GeoItemRenderer<BananaBunchDisplayItem> {
    public BananaBunchDisplayItemRenderer() {
        super((GeoModel)new BananaBunchDisplayModel());
    }

    public RenderType getRenderType(BananaBunchDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

