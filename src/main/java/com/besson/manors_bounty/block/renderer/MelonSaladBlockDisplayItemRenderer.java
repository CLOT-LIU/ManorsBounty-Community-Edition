package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.MelonSaladBlockDisplayItem;
import com.besson.manors_bounty.block.model.MelonSaladBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class MelonSaladBlockDisplayItemRenderer
extends GeoItemRenderer<MelonSaladBlockDisplayItem> {
    public MelonSaladBlockDisplayItemRenderer() {
        super((GeoModel)new MelonSaladBlockDisplayModel());
    }

    public RenderType getRenderType(MelonSaladBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

