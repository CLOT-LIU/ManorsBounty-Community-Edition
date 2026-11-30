package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.MagicCircleCarpetDisplayItem;
import com.besson.manors_bounty.block.model.MagicCircleCarpetDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class MagicCircleCarpetDisplayItemRenderer
extends GeoItemRenderer<MagicCircleCarpetDisplayItem> {
    public MagicCircleCarpetDisplayItemRenderer() {
        super((GeoModel)new MagicCircleCarpetDisplayModel());
    }

    public RenderType getRenderType(MagicCircleCarpetDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

