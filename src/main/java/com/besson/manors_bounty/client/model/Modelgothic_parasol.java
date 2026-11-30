package com.besson.manors_bounty.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class Modelgothic_parasol<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("manors_bounty", "modelgothic_parasol"), "main");
    public final ModelPart body;
    public final ModelPart root;
    public final ModelPart bone;
    public final ModelPart gothic_parasol;
    public final ModelPart gothic_parasol2;
    public final ModelPart gothic_parasol3;
    public final ModelPart gothic_parasol4;
    public final ModelPart gothic_parasol5;

    public Modelgothic_parasol(ModelPart root) {
        this.body = root.getChild("body");
        this.root = this.body.getChild("root");
        this.bone = this.root.getChild("bone");
        this.gothic_parasol = this.root.getChild("gothic_parasol");
        this.gothic_parasol2 = this.root.getChild("gothic_parasol2");
        this.gothic_parasol3 = this.root.getChild("gothic_parasol3");
        this.gothic_parasol4 = this.root.getChild("gothic_parasol4");
        this.gothic_parasol5 = this.root.getChild("gothic_parasol5");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition root = body.addOrReplaceChild("root", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.5f, -16.0f, -10.5f, 15.0f, 5.0f, 15.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(0, 21).mirror().addBox(0.5f, -20.0f, -8.5f, 11.0f, 4.0f, 11.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(30, 40).mirror().addBox(5.0f, -23.5f, -4.0f, 2.0f, 21.0f, 2.0f, new CubeDeformation(-0.1f)).mirror(false).texOffs(44, 21).mirror().addBox(4.5f, -2.75f, -4.5f, 3.0f, 2.0f, 3.0f, new CubeDeformation(-0.1f)).mirror(false).texOffs(38, 40).mirror().addBox(2.5f, -1.0f, -4.5f, 5.0f, 3.0f, 3.0f, new CubeDeformation(-0.1f)).mirror(false), PartPose.offsetAndRotation((float)0.75f, (float)2.5f, (float)-6.0f, (float)-2.615f, (float)0.0497f, (float)-2.961f));
        PartDefinition bone = root.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)18.0f, (float)2.0f));
        PartDefinition gothic_parasol = root.addOrReplaceChild("gothic_parasol", CubeListBuilder.create(), PartPose.offset((float)6.0f, (float)2.0f, (float)-3.0f));
        PartDefinition cube_r1 = gothic_parasol.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(38, 36).mirror().addBox(-1.0f, -4.0f, -1.0f, 17.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-7.5f, (float)-19.75f, (float)8.45f, (float)1.0908f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r2 = gothic_parasol.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(38, 36).mirror().addBox(-1.0f, -4.0f, 1.0f, 17.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-7.5f, (float)-19.75f, (float)-8.45f, (float)-1.0908f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r3 = gothic_parasol.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(38, 36).mirror().addBox(-1.0f, -4.0f, -1.0f, 17.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)8.5f, (float)-19.75f, (float)7.45f, (float)1.0908f, (float)1.5708f, (float)0.0f));
        PartDefinition cube_r4 = gothic_parasol.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(38, 36).addBox(-16.0f, -4.0f, -1.0f, 17.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-8.5f, (float)-19.75f, (float)7.45f, (float)1.0908f, (float)-1.5708f, (float)0.0f));
        PartDefinition gothic_parasol2 = root.addOrReplaceChild("gothic_parasol2", CubeListBuilder.create(), PartPose.offset((float)6.0f, (float)2.0f, (float)-3.0f));
        PartDefinition cube_r5 = gothic_parasol2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(38, 36).mirror().addBox(-1.0f, -4.0f, -1.0f, 17.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-7.5f, (float)-14.0f, (float)10.5f, (float)0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r6 = gothic_parasol2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(38, 36).mirror().addBox(-1.0f, -4.0f, 1.0f, 17.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-7.5f, (float)-14.0f, (float)-10.5f, (float)-0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r7 = gothic_parasol2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(38, 36).mirror().addBox(-1.0f, -4.0f, 1.0f, 17.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-10.5f, (float)-14.0f, (float)7.5f, (float)-0.7854f, (float)1.5708f, (float)0.0f));
        PartDefinition cube_r8 = gothic_parasol2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(38, 36).addBox(-16.0f, -4.0f, 1.0f, 17.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)10.5f, (float)-14.0f, (float)7.5f, (float)-0.7854f, (float)-1.5708f, (float)0.0f));
        PartDefinition gothic_parasol3 = root.addOrReplaceChild("gothic_parasol3", CubeListBuilder.create(), PartPose.offset((float)6.0f, (float)2.0f, (float)-3.0f));
        PartDefinition cube_r9 = gothic_parasol3.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 36).mirror().addBox(-1.0f, -4.0f, -1.0f, 19.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-8.5f, (float)-12.0f, (float)9.0f, (float)0.3927f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r10 = gothic_parasol3.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 36).mirror().addBox(-1.0f, -4.0f, 1.0f, 19.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-8.5f, (float)-12.0f, (float)-9.0f, (float)-0.3927f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r11 = gothic_parasol3.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 36).mirror().addBox(-1.0f, -4.0f, -1.0f, 19.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)9.0f, (float)-12.0f, (float)8.5f, (float)0.3927f, (float)1.5708f, (float)0.0f));
        PartDefinition cube_r12 = gothic_parasol3.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(0, 36).addBox(-18.0f, -4.0f, -1.0f, 19.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-9.0f, (float)-12.0f, (float)8.5f, (float)0.3927f, (float)-1.5708f, (float)0.0f));
        PartDefinition gothic_parasol4 = root.addOrReplaceChild("gothic_parasol4", CubeListBuilder.create(), PartPose.offset((float)6.0f, (float)2.0f, (float)-3.0f));
        PartDefinition cube_r13 = gothic_parasol4.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(0, 40).addBox(-14.0f, -8.0f, 1.0f, 15.0f, 8.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-1.5786f, (float)-12.0f, (float)-6.5f, (float)0.8727f, (float)1.5708f, (float)0.0f));
        PartDefinition cube_r14 = gothic_parasol4.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 40).mirror().addBox(-1.0f, -8.0f, 1.0f, 15.0f, 8.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)1.5786f, (float)-12.0f, (float)-6.5f, (float)0.8727f, (float)-1.5708f, (float)0.0f));
        PartDefinition cube_r15 = gothic_parasol4.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 40).mirror().addBox(-1.0f, -8.0f, 1.0f, 15.0f, 8.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-6.5f, (float)-12.0f, (float)-1.55f, (float)0.8727f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r16 = gothic_parasol4.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 40).mirror().addBox(-1.0f, -8.0f, -1.0f, 15.0f, 8.0f, 0.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-6.5f, (float)-12.0f, (float)1.55f, (float)-0.8727f, (float)0.0f, (float)0.0f));
        PartDefinition gothic_parasol5 = root.addOrReplaceChild("gothic_parasol5", CubeListBuilder.create(), PartPose.offset((float)6.0f, (float)2.0f, (float)-3.0f));
        PartDefinition cube_r17 = gothic_parasol5.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(45, 0).addBox(-7.0f, -8.0f, -1.0f, 8.0f, 8.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-17.25f, (float)-8.85f, (float)-0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r18 = gothic_parasol5.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(45, 0).addBox(-7.0f, -8.0f, 1.0f, 8.0f, 8.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)3.0f, (float)-17.25f, (float)8.85f, (float)0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r19 = gothic_parasol5.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(45, -8).addBox(1.0f, -8.0f, -1.0f, 0.0f, 8.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)8.85f, (float)-17.25f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)-0.7854f));
        PartDefinition cube_r20 = gothic_parasol5.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(45, -8).mirror().addBox(-1.0f, -8.0f, -1.0f, 0.0f, 8.0f, 8.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-8.85f, (float)-17.25f, (float)-3.0f, (float)0.0f, (float)0.0f, (float)0.7854f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)128, (int)128);
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

