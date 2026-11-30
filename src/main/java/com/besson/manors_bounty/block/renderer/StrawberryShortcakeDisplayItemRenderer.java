package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.StrawberryShortcakeDisplayItem;
import com.besson.manors_bounty.block.model.StrawberryShortcakeDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class StrawberryShortcakeDisplayItemRenderer
extends GeoItemRenderer<StrawberryShortcakeDisplayItem> {
    public StrawberryShortcakeDisplayItemRenderer() {
        super((GeoModel)new StrawberryShortcakeDisplayModel());
    }

    public RenderType getRenderType(StrawberryShortcakeDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

