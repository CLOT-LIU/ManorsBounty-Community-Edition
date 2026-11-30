package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.GooseberryFoolBlockDisplayItem;
import com.besson.manors_bounty.block.model.GooseberryFoolBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class GooseberryFoolBlockDisplayItemRenderer
extends GeoItemRenderer<GooseberryFoolBlockDisplayItem> {
    public GooseberryFoolBlockDisplayItemRenderer() {
        super((GeoModel)new GooseberryFoolBlockDisplayModel());
    }

    public RenderType getRenderType(GooseberryFoolBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

