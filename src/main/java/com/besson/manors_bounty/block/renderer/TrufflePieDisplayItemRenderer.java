package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.TrufflePieDisplayItem;
import com.besson.manors_bounty.block.model.TrufflePieDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class TrufflePieDisplayItemRenderer
extends GeoItemRenderer<TrufflePieDisplayItem> {
    public TrufflePieDisplayItemRenderer() {
        super((GeoModel)new TrufflePieDisplayModel());
    }

    public RenderType getRenderType(TrufflePieDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

