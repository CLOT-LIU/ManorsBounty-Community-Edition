package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.CosmicDragonSaladBlockDisplayItem;
import com.besson.manors_bounty.block.model.CosmicDragonSaladBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class CosmicDragonSaladBlockDisplayItemRenderer
extends GeoItemRenderer<CosmicDragonSaladBlockDisplayItem> {
    public CosmicDragonSaladBlockDisplayItemRenderer() {
        super((GeoModel)new CosmicDragonSaladBlockDisplayModel());
    }

    public RenderType getRenderType(CosmicDragonSaladBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

