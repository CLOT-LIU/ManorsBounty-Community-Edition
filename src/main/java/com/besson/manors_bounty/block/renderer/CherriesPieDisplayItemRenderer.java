package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.CherriesPieDisplayItem;
import com.besson.manors_bounty.block.model.CherriesPieDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class CherriesPieDisplayItemRenderer
extends GeoItemRenderer<CherriesPieDisplayItem> {
    public CherriesPieDisplayItemRenderer() {
        super((GeoModel)new CherriesPieDisplayModel());
    }

    public RenderType getRenderType(CherriesPieDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

