package com.besson.manors_bounty.client.connected;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;

public class SpriteShiftEntry {
    protected ResourceLocation originalLocation;
    protected ResourceLocation targetLocation;

    public void set(ResourceLocation original, ResourceLocation target) {
        this.originalLocation = original;
        this.targetLocation = target;
    }

    public TextureAtlasSprite getOriginal() {
        return this.getSprite(this.originalLocation);
    }

    public TextureAtlasSprite getTarget() {
        return this.getSprite(this.targetLocation);
    }

    private TextureAtlasSprite getSprite(ResourceLocation loc) {
        return Minecraft.getInstance().getModelManager().getAtlas(InventoryMenu.BLOCK_ATLAS).getSprite(loc);
    }

    public static float getUnInterpolatedU(TextureAtlasSprite sprite, float u) {
        float f = sprite.getU1() - sprite.getU0();
        return (u - sprite.getU0()) / f * 16.0f;
    }

    public static float getUnInterpolatedV(TextureAtlasSprite sprite, float v) {
        float f = sprite.getV1() - sprite.getV0();
        return (v - sprite.getV0()) / f * 16.0f;
    }
}

