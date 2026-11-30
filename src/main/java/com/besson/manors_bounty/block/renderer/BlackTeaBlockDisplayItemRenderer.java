package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.BlackTeaBlockDisplayItem;
import com.besson.manors_bounty.block.model.BlackTeaBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class BlackTeaBlockDisplayItemRenderer
extends GeoItemRenderer<BlackTeaBlockDisplayItem> {
    public BlackTeaBlockDisplayItemRenderer() {
        super((GeoModel)new BlackTeaBlockDisplayModel());
    }

    public RenderType getRenderType(BlackTeaBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

