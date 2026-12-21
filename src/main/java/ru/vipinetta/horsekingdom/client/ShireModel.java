package ru.vipinetta.horsekingdom.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.horse.Horse;

/**
 * Dedicated Shire geometry for Horse Kingdom.
 *
 * This is a complete breed silhouette, not a collection of cubes drawn over
 * the vanilla horse. The renderer integration must select this model for
 * SHIRE entities before it can appear in game.
 */
public final class ShireModel extends EntityModel<Horse> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation("horsekingdom", "shire"), "main");

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart frontLeftLeg;
    private final ModelPart frontRightLeg;
    private final ModelPart rearLeftLeg;
    private final ModelPart rearRightLeg;
    private final ModelPart mane;
    private final ModelPart tail;
    private final ModelPart frontLeftFeather;
    private final ModelPart frontRightFeather;
    private final ModelPart rearLeftFeather;
    private final ModelPart rearRightFeather;

    public ShireModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.neck = root.getChild("neck");
        this.head = neck.getChild("head");
        this.frontLeftLeg = root.getChild("front_left_leg");
        this.frontRightLeg = root.getChild("front_right_leg");
        this.rearLeftLeg = root.getChild("rear_left_leg");
        this.rearRightLeg = root.getChild("rear_right_leg");
        this.mane = neck.getChild("mane");
        this.tail = body.getChild("tail");
        this.frontLeftFeather = frontLeftLeg.getChild("feather");
        this.frontRightFeather = frontRightLeg.getChild("feather");
        this.rearLeftFeather = rearLeftLeg.getChild("feather");
        this.rearRightFeather = rearRightLeg.getChild("feather");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Broad, deep draft-horse barrel and powerful shoulder.
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-7.0F, -7.0F, -13.0F, 14.0F, 14.0F, 27.0F)
                        .texOffs(0, 42).addBox(-7.5F, -6.0F, -10.0F, 15.0F, 12.0F, 13.0F),
                PartPose.offset(0.0F, 10.0F, 2.0F));

        body.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(42, 42)
                        .addBox(-2.0F, 0.0F, -1.5F, 4.0F, 13.0F, 3.0F),
                PartPose.offset(0.0F, -1.0F, 13.0F));

        // Thick arched neck and broad Shire head.
        PartDefinition neck = root.addOrReplaceChild("neck",
                CubeListBuilder.create().texOffs(0, 68)
                        .addBox(-4.5F, -13.0F, -5.0F, 9.0F, 17.0F, 10.0F),
                PartPose.offset(0.0F, 5.0F, -10.0F));

        neck.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(38, 68)
                        .addBox(-3.5F, -5.0F, -9.0F, 7.0F, 8.0F, 11.0F)
                        .texOffs(74, 68).addBox(-2.5F, -1.0F, -14.0F, 5.0F, 4.0F, 6.0F)
                        .texOffs(74, 78).addBox(-3.0F, -10.0F, -4.0F, 2.0F, 5.0F, 2.0F)
                        .addBox(1.0F, -10.0F, -4.0F, 2.0F, 5.0F, 2.0F),
                PartPose.offset(0.0F, -10.0F, -1.0F));

        // A continuous raised mane, forelock and cheek locks.
        neck.addOrReplaceChild("mane",
                CubeListBuilder.create().texOffs(88, 0)
                        .addBox(-2.5F, -13.5F, -3.0F, 5.0F, 16.0F, 6.0F)
                        .texOffs(88, 24).addBox(-3.5F, -2.0F, -7.0F, 7.0F, 5.0F, 8.0F),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        // Four sturdy legs, with feathering built into each animated leg part.
        addLeg(root, "front_left_leg", 4.5F, 10.0F, -8.0F, true);
        addLeg(root, "front_right_leg", -4.5F, 10.0F, -8.0F, true);
        addLeg(root, "rear_left_leg", 4.5F, 10.0F, 10.0F, true);
        addLeg(root, "rear_right_leg", -4.5F, 10.0F, 10.0F, true);

        return LayerDefinition.create(mesh, 128, 128);
    }

    private static void addLeg(PartDefinition root, String name,
                               float x, float y, float z, boolean feathered) {
        PartDefinition leg = root.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(52, 92)
                        .addBox(-2.5F, -1.0F, -2.5F, 5.0F, 14.0F, 5.0F)
                        .texOffs(72, 92).addBox(-2.0F, 10.0F, -2.0F, 4.0F, 5.0F, 4.0F),
                PartPose.offset(x, y, z));
        if (feathered) {
            leg.addOrReplaceChild("feather",
                    CubeListBuilder.create().texOffs(88, 40)
                            .addBox(-3.5F, 7.0F, -3.5F, 7.0F, 7.0F, 7.0F)
                            .texOffs(88, 54).addBox(-3.0F, 11.0F, -3.0F, 6.0F, 4.0F, 6.0F),
                    PartPose.ZERO);
        }
    }

    @Override
    public void setupAnim(Horse horse, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float walk = limbSwing * 0.6662F;
        float swing = Math.min(1.0F, limbSwingAmount) * 0.85F;
        frontLeftLeg.xRot = Mth.cos(walk) * swing;
        frontRightLeg.xRot = Mth.cos(walk + (float)Math.PI) * swing;
        rearLeftLeg.xRot = Mth.cos(walk + (float)Math.PI) * swing;
        rearRightLeg.xRot = Mth.cos(walk) * swing;
        neck.yRot = netHeadYaw * ((float)Math.PI / 180.0F) * 0.45F;
        head.xRot = headPitch * ((float)Math.PI / 180.0F) * 0.55F;
        mane.xRot = neck.xRot * -0.15F;
        tail.xRot = Mth.sin(ageInTicks * 0.08F) * 0.08F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack,
                               com.mojang.blaze3d.vertex.VertexConsumer buffer,
                               int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        root.render(poseStack, buffer, packedLight, packedOverlay,
                red, green, blue, alpha);
    }
}
