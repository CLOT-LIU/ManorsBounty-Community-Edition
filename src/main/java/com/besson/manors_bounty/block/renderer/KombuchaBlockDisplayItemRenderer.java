package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.KombuchaBlockDisplayItem;
import com.besson.manors_bounty.block.model.KombuchaBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class KombuchaBlockDisplayItemRenderer
extends GeoItemRenderer<KombuchaBlockDisplayItem> {
    public KombuchaBlockDisplayItemRenderer() {
        super((GeoModel)new KombuchaBlockDisplayModel());
    }

    public RenderType getRenderType(KombuchaBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

