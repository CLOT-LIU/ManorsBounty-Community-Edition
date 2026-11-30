package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.HawaiianPizzaDisplayItem;
import com.besson.manors_bounty.block.model.HawaiianPizzaDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class HawaiianPizzaDisplayItemRenderer
extends GeoItemRenderer<HawaiianPizzaDisplayItem> {
    public HawaiianPizzaDisplayItemRenderer() {
        super((GeoModel)new HawaiianPizzaDisplayModel());
    }

    public RenderType getRenderType(HawaiianPizzaDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

