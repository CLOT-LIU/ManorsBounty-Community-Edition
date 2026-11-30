package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.MisoSoupBlockDisplayItem;
import com.besson.manors_bounty.block.model.MisoSoupBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class MisoSoupBlockDisplayItemRenderer
extends GeoItemRenderer<MisoSoupBlockDisplayItem> {
    public MisoSoupBlockDisplayItemRenderer() {
        super((GeoModel)new MisoSoupBlockDisplayModel());
    }

    public RenderType getRenderType(MisoSoupBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

