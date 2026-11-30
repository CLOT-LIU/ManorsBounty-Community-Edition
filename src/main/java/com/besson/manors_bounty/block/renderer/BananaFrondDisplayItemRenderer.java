package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.BananaFrondDisplayItem;
import com.besson.manors_bounty.block.model.BananaFrondDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class BananaFrondDisplayItemRenderer
extends GeoItemRenderer<BananaFrondDisplayItem> {
    public BananaFrondDisplayItemRenderer() {
        super((GeoModel)new BananaFrondDisplayModel());
    }

    public RenderType getRenderType(BananaFrondDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

