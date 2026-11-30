package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.SeafoodPizzaDisplayItem;
import com.besson.manors_bounty.block.model.SeafoodPizzaDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class SeafoodPizzaDisplayItemRenderer
extends GeoItemRenderer<SeafoodPizzaDisplayItem> {
    public SeafoodPizzaDisplayItemRenderer() {
        super((GeoModel)new SeafoodPizzaDisplayModel());
    }

    public RenderType getRenderType(SeafoodPizzaDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

