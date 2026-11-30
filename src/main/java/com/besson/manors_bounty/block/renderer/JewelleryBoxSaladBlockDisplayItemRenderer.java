package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.JewelleryBoxSaladBlockDisplayItem;
import com.besson.manors_bounty.block.model.JewelleryBoxSaladBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class JewelleryBoxSaladBlockDisplayItemRenderer
extends GeoItemRenderer<JewelleryBoxSaladBlockDisplayItem> {
    public JewelleryBoxSaladBlockDisplayItemRenderer() {
        super((GeoModel)new JewelleryBoxSaladBlockDisplayModel());
    }

    public RenderType getRenderType(JewelleryBoxSaladBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

