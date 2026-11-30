package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.display.DurianMileCrepeCakeBlockDisplayItem;
import com.besson.manors_bounty.block.model.DurianMileCrepeCakeBlockDisplayModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class DurianMileCrepeCakeBlockDisplayItemRenderer
extends GeoItemRenderer<DurianMileCrepeCakeBlockDisplayItem> {
    public DurianMileCrepeCakeBlockDisplayItemRenderer() {
        super((GeoModel)new DurianMileCrepeCakeBlockDisplayModel());
    }

    public RenderType getRenderType(DurianMileCrepeCakeBlockDisplayItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

