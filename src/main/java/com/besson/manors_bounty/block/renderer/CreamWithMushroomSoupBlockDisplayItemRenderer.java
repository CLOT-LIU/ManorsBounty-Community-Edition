package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.CreamWithMushroomSoupBlockDisplayItem;
import com.besson.manors_bounty.block.model.CreamWithMushroomSoupBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class CreamWithMushroomSoupBlockDisplayItemRenderer
extends GeoItemRenderer<CreamWithMushroomSoupBlockDisplayItem> {
    public CreamWithMushroomSoupBlockDisplayItemRenderer() {
        super((GeoModel)new CreamWithMushroomSoupBlockDisplayModel());
    }

    public RenderType getRenderType(CreamWithMushroomSoupBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

