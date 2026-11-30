package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.FruitwoodBowlDisplayItem;
import com.besson.manors_bounty.block.model.FruitwoodBowlDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class FruitwoodBowlDisplayItemRenderer
extends GeoItemRenderer<FruitwoodBowlDisplayItem> {
    public FruitwoodBowlDisplayItemRenderer() {
        super((GeoModel)new FruitwoodBowlDisplayModel());
    }

    public RenderType getRenderType(FruitwoodBowlDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

