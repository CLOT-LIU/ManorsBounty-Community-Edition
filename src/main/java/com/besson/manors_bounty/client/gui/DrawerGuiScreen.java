package com.besson.manors_bounty.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import com.besson.manors_bounty.ManorsBountyMod;
import com.besson.manors_bounty.network.DrawerGuiButtonMessage;
import com.besson.manors_bounty.procedures.DrawerTitleReturnProcedure;
import com.besson.manors_bounty.procedures.InventoryTitleReturnProcedure;
import com.besson.manors_bounty.procedures.ProfilesButtonTipsReturnProcedure;
import com.besson.manors_bounty.world.inventory.DrawerGuiMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;

public class DrawerGuiScreen
extends AbstractContainerScreen<DrawerGuiMenu> {
    private static final HashMap<String, Object> guistate = DrawerGuiMenu.guistate;
    private final Level world;
    private final int x;
    private final int y;
    private final int z;
    private final Player entity;
    ImageButton imagebutton_profiles_button;
    ImageButton imagebutton_profiles_button1;
    private static final ResourceLocation texture = ResourceLocation.parse("manors_bounty:textures/screens/drawer_gui.png");

    public DrawerGuiScreen(DrawerGuiMenu container, Inventory inventory, Component text) {
        super(container, inventory, text);
        this.world = container.world;
        this.x = container.x;
        this.y = container.y;
        this.z = container.z;
        this.entity = container.entity;
        this.imageWidth = 176;
        this.imageHeight = 197;
    }

    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
        if (mouseX > this.leftPos + 158 && mouseX < this.leftPos + 168 && mouseY > this.topPos + 5 && mouseY < this.topPos + 15) {
            guiGraphics.renderTooltip(this.font, (Component)Component.literal((String)ProfilesButtonTipsReturnProcedure.execute()), mouseX, mouseY);
        }
        if (mouseX > this.leftPos + 158 && mouseX < this.leftPos + 168 && mouseY > this.topPos + 54 && mouseY < this.topPos + 64) {
            guiGraphics.renderTooltip(this.font, (Component)Component.literal((String)ProfilesButtonTipsReturnProcedure.execute()), mouseX, mouseY);
        }
    }

    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        guiGraphics.blit(texture, this.leftPos, this.topPos, 0.0f, 0.0f, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
        guiGraphics.blit(ResourceLocation.parse("manors_bounty:textures/screens/profiles_button_click.png"), this.leftPos + 158, this.topPos + 5, 0.0f, 0.0f, 10, 10, 10, 10);
        guiGraphics.blit(ResourceLocation.parse("manors_bounty:textures/screens/profiles_button_click.png"), this.leftPos + 158, this.topPos + 54, 0.0f, 0.0f, 10, 10, 10, 10);
        RenderSystem.disableBlend();
    }

    public boolean keyPressed(int key, int b, int c) {
        if (key == 256) {
            this.minecraft.player.closeContainer();
            return true;
        }
        return super.keyPressed(key, b, c);
    }

    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font, InventoryTitleReturnProcedure.execute(), 8, 103, -12829636, false);
        guiGraphics.drawString(this.font, DrawerTitleReturnProcedure.execute(), 8, 6, -12829636, false);
    }

    public void init() {
        super.init();
        this.imagebutton_profiles_button = new ImageButton(this.leftPos + 158, this.topPos + 5, 10, 10, 0, 0, 10, ResourceLocation.parse("manors_bounty:textures/screens/atlas/imagebutton_profiles_button.png"), 10, 20, e -> {
            ManorsBountyMod.PACKET_HANDLER.sendToServer(new DrawerGuiButtonMessage(0, this.x, this.y, this.z));
            DrawerGuiButtonMessage.handleButtonAction(this.entity, 0, this.x, this.y, this.z);
        }){

            public void renderTexture(GuiGraphics pGuiGraphics, ResourceLocation pTexture, int pX, int pY, int pUOffset, int pVOffset, int pTextureDifference, int pWidth, int pHeight, int pTextureWidth, int pTextureHeight) {
                RenderSystem.enableDepthTest();
                RenderSystem.enableBlend();
                if (this.isHovered()) {
                    pGuiGraphics.setColor(1.0f, 1.0f, 1.0f, 0.0f);
                }
                pGuiGraphics.blit(pTexture, pX, pY, (float)pUOffset, (float)pVOffset, pWidth, pHeight, pTextureWidth, pTextureHeight);
                if (this.isHovered()) {
                    pGuiGraphics.setColor(1.0f, 1.0f, 1.0f, 1.0f);
                }
            }
        };
        guistate.put("button:imagebutton_profiles_button", this.imagebutton_profiles_button);
        this.addRenderableWidget(this.imagebutton_profiles_button);
        this.imagebutton_profiles_button1 = new ImageButton(this.leftPos + 158, this.topPos + 54, 10, 10, 0, 0, 10, ResourceLocation.parse("manors_bounty:textures/screens/atlas/imagebutton_profiles_button1.png"), 10, 20, e -> {
            ManorsBountyMod.PACKET_HANDLER.sendToServer(new DrawerGuiButtonMessage(1, this.x, this.y, this.z));
            DrawerGuiButtonMessage.handleButtonAction(this.entity, 1, this.x, this.y, this.z);
        }){

            public void renderTexture(GuiGraphics pGuiGraphics, ResourceLocation pTexture, int pX, int pY, int pUOffset, int pVOffset, int pTextureDifference, int pWidth, int pHeight, int pTextureWidth, int pTextureHeight) {
                RenderSystem.enableDepthTest();
                RenderSystem.enableBlend();
                if (this.isHovered()) {
                    pGuiGraphics.setColor(1.0f, 1.0f, 1.0f, 0.0f);
                }
                pGuiGraphics.blit(pTexture, pX, pY, (float)pUOffset, (float)pVOffset, pWidth, pHeight, pTextureWidth, pTextureHeight);
                if (this.isHovered()) {
                    pGuiGraphics.setColor(1.0f, 1.0f, 1.0f, 1.0f);
                }
            }
        };
        guistate.put("button:imagebutton_profiles_button1", this.imagebutton_profiles_button1);
        this.addRenderableWidget(this.imagebutton_profiles_button1);
    }
}

