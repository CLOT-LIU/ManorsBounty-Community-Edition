package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.FruitFlavoredKombuchaBlockDisplayItem;
import com.besson.manors_bounty.block.model.FruitFlavoredKombuchaBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class FruitFlavoredKombuchaBlockDisplayItemRenderer
extends GeoItemRenderer<FruitFlavoredKombuchaBlockDisplayItem> {
    public FruitFlavoredKombuchaBlockDisplayItemRenderer() {
        super((GeoModel)new FruitFlavoredKombuchaBlockDisplayModel());
    }

    public RenderType getRenderType(FruitFlavoredKombuchaBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

