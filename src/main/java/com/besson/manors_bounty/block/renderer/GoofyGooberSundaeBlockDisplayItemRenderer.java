package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.GoofyGooberSundaeBlockDisplayItem;
import com.besson.manors_bounty.block.model.GoofyGooberSundaeBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class GoofyGooberSundaeBlockDisplayItemRenderer
extends GeoItemRenderer<GoofyGooberSundaeBlockDisplayItem> {
    public GoofyGooberSundaeBlockDisplayItemRenderer() {
        super((GeoModel)new GoofyGooberSundaeBlockDisplayModel());
    }

    public RenderType getRenderType(GoofyGooberSundaeBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

