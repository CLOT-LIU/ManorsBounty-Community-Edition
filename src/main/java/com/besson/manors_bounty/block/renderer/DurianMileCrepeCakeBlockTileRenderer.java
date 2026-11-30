package com.besson.manors_bounty.block.renderer;

import com.besson.manors_bounty.block.entity.DurianMileCrepeCakeBlockTileEntity;
import com.besson.manors_bounty.block.model.DurianMileCrepeCakeBlockBlockModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class DurianMileCrepeCakeBlockTileRenderer
extends GeoBlockRenderer<DurianMileCrepeCakeBlockTileEntity> {
    public DurianMileCrepeCakeBlockTileRenderer() {
        super((GeoModel)new DurianMileCrepeCakeBlockBlockModel());
    }

    public RenderType getRenderType(DurianMileCrepeCakeBlockTileEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent((ResourceLocation)this.getTextureLocation(animatable));
    }
}

