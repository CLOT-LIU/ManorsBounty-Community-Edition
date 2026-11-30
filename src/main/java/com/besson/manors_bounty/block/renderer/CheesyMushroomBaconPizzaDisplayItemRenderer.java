package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.CheesyMushroomBaconPizzaDisplayItem;
import com.besson.manors_bounty.block.model.CheesyMushroomBaconPizzaDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class CheesyMushroomBaconPizzaDisplayItemRenderer
extends GeoItemRenderer<CheesyMushroomBaconPizzaDisplayItem> {
    public CheesyMushroomBaconPizzaDisplayItemRenderer() {
        super((GeoModel)new CheesyMushroomBaconPizzaDisplayModel());
    }

    public RenderType getRenderType(CheesyMushroomBaconPizzaDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

