package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.BananaFrondSaplingDisplayItem;
import com.besson.manors_bounty.block.model.BananaFrondSaplingDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class BananaFrondSaplingDisplayItemRenderer
extends GeoItemRenderer<BananaFrondSaplingDisplayItem> {
    public BananaFrondSaplingDisplayItemRenderer() {
        super((GeoModel)new BananaFrondSaplingDisplayModel());
    }

    public RenderType getRenderType(BananaFrondSaplingDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

