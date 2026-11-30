package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.PepperoniPizzaDisplayItem;
import com.besson.manors_bounty.block.model.PepperoniPizzaDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PepperoniPizzaDisplayItemRenderer
extends GeoItemRenderer<PepperoniPizzaDisplayItem> {
    public PepperoniPizzaDisplayItemRenderer() {
        super((GeoModel)new PepperoniPizzaDisplayModel());
    }

    public RenderType getRenderType(PepperoniPizzaDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

