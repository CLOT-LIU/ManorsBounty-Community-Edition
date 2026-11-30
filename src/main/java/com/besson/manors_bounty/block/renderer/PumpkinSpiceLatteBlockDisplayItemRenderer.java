package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.PumpkinSpiceLatteBlockDisplayItem;
import com.besson.manors_bounty.block.model.PumpkinSpiceLatteBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PumpkinSpiceLatteBlockDisplayItemRenderer
extends GeoItemRenderer<PumpkinSpiceLatteBlockDisplayItem> {
    public PumpkinSpiceLatteBlockDisplayItemRenderer() {
        super((GeoModel)new PumpkinSpiceLatteBlockDisplayModel());
    }

    public RenderType getRenderType(PumpkinSpiceLatteBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

