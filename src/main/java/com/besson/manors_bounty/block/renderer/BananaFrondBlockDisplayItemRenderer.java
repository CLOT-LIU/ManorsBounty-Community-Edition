package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.BananaFrondBlockDisplayItem;
import com.besson.manors_bounty.block.model.BananaFrondBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class BananaFrondBlockDisplayItemRenderer
extends GeoItemRenderer<BananaFrondBlockDisplayItem> {
    public BananaFrondBlockDisplayItemRenderer() {
        super((GeoModel)new BananaFrondBlockDisplayModel());
    }

    public RenderType getRenderType(BananaFrondBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

