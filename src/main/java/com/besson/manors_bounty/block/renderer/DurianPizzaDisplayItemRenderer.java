package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.DurianPizzaDisplayItem;
import com.besson.manors_bounty.block.model.DurianPizzaDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class DurianPizzaDisplayItemRenderer
extends GeoItemRenderer<DurianPizzaDisplayItem> {
    public DurianPizzaDisplayItemRenderer() {
        super((GeoModel)new DurianPizzaDisplayModel());
    }

    public RenderType getRenderType(DurianPizzaDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

