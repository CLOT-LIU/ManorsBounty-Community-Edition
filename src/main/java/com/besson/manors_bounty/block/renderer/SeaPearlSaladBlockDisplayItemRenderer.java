package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.SeaPearlSaladBlockDisplayItem;
import com.besson.manors_bounty.block.model.SeaPearlSaladBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class SeaPearlSaladBlockDisplayItemRenderer
extends GeoItemRenderer<SeaPearlSaladBlockDisplayItem> {
    public SeaPearlSaladBlockDisplayItemRenderer() {
        super((GeoModel)new SeaPearlSaladBlockDisplayModel());
    }

    public RenderType getRenderType(SeaPearlSaladBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

