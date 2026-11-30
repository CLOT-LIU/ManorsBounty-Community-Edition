package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.FloralKombuchaBlockDisplayItem;
import com.besson.manors_bounty.block.model.FloralKombuchaBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class FloralKombuchaBlockDisplayItemRenderer
extends GeoItemRenderer<FloralKombuchaBlockDisplayItem> {
    public FloralKombuchaBlockDisplayItemRenderer() {
        super((GeoModel)new FloralKombuchaBlockDisplayModel());
    }

    public RenderType getRenderType(FloralKombuchaBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

