package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.BananaTreeBunchDisplayItem;
import com.besson.manors_bounty.block.model.BananaTreeBunchDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class BananaTreeBunchDisplayItemRenderer
extends GeoItemRenderer<BananaTreeBunchDisplayItem> {
    public BananaTreeBunchDisplayItemRenderer() {
        super((GeoModel)new BananaTreeBunchDisplayModel());
    }

    public RenderType getRenderType(BananaTreeBunchDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

