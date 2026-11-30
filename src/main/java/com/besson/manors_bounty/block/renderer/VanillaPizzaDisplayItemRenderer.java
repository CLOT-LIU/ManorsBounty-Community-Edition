package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.VanillaPizzaDisplayItem;
import com.besson.manors_bounty.block.model.VanillaPizzaDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class VanillaPizzaDisplayItemRenderer
extends GeoItemRenderer<VanillaPizzaDisplayItem> {
    public VanillaPizzaDisplayItemRenderer() {
        super((GeoModel)new VanillaPizzaDisplayModel());
    }

    public RenderType getRenderType(VanillaPizzaDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

