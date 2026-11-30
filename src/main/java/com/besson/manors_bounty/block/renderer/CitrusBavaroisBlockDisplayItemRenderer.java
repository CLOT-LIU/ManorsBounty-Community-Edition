package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.CitrusBavaroisBlockDisplayItem;
import com.besson.manors_bounty.block.model.CitrusBavaroisBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class CitrusBavaroisBlockDisplayItemRenderer
extends GeoItemRenderer<CitrusBavaroisBlockDisplayItem> {
    public CitrusBavaroisBlockDisplayItemRenderer() {
        super((GeoModel)new CitrusBavaroisBlockDisplayModel());
    }

    public RenderType getRenderType(CitrusBavaroisBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

