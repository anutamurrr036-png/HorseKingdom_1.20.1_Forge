package ru.vipinetta.horsekingdom.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HorseModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.HorseRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.vipinetta.horsekingdom.genetics.HorseBreed;
import ru.vipinetta.horsekingdom.genetics.HorseGenes;

/**
 * First breed-specific 3D details: thick Shire mane and feathered legs.
 * The vanilla horse body and its animations remain untouched.
 */
@Mod.EventBusSubscriber(modid = "horsekingdom", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ShireVisualLayer {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("minecraft", "textures/entity/horse/horse_brown.png");
    private static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation("horsekingdom", "shire_details"), "main");

    private ShireVisualLayer() {}

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LAYER, ShireVisualLayer::createLayer);
    }

    @SubscribeEvent
    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void attachLayer(EntityRenderersEvent.AddLayers event) {
        if (event.getRenderer(net.minecraft.world.entity.EntityType.HORSE) instanceof HorseRenderer renderer) {
            renderer.addLayer(new ShireLayer(renderer, event.getContext().getModelSet().bakeLayer(LAYER)));
        }
    }

    private static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Thick, raised mane running from the poll down the crest of the neck.
        root.addOrReplaceChild("mane_main",
                CubeListBuilder.create()
                        .texOffs(0, 32).addBox(-1.9F, -8.0F, -2.8F, 3.8F, 10.0F, 3.6F),
                PartPose.offset(0.0F, 3.0F, -5.0F));
        root.addOrReplaceChild("mane_forelock",
                CubeListBuilder.create()
                        .texOffs(16, 32).addBox(-2.2F, -2.0F, -1.0F, 4.4F, 3.0F, 2.4F),
                PartPose.offset(0.0F, -4.0F, -7.0F));

        // Four separate feather cuffs make the Shire silhouette recognizable.
        root.addOrReplaceChild("front_left_feather",
                CubeListBuilder.create().texOffs(0, 48)
                        .addBox(-2.2F, -1.0F, -2.0F, 4.4F, 4.0F, 4.0F),
                PartPose.offset(3.0F, 10.0F, -6.0F));
        root.addOrReplaceChild("front_right_feather",
                CubeListBuilder.create().texOffs(0, 48)
                        .addBox(-2.2F, -1.0F, -2.0F, 4.4F, 4.0F, 4.0F),
                PartPose.offset(-3.0F, 10.0F, -6.0F));
        root.addOrReplaceChild("rear_left_feather",
                CubeListBuilder.create().texOffs(0, 48)
                        .addBox(-2.2F, -1.0F, -2.0F, 4.4F, 4.0F, 4.0F),
                PartPose.offset(3.0F, 10.0F, 6.0F));
        root.addOrReplaceChild("rear_right_feather",
                CubeListBuilder.create().texOffs(0, 48)
                        .addBox(-2.2F, -1.0F, -2.0F, 4.4F, 4.0F, 4.0F),
                PartPose.offset(-3.0F, 10.0F, 6.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    private static final class ShireLayer extends RenderLayer<Horse, HorseModel<Horse>> {
        private final ModelPart details;

        private ShireLayer(RenderLayerParent<Horse, HorseModel<Horse>> parent, ModelPart details) {
            super(parent);
            this.details = details;
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource buffers, int packedLight,
                           Horse horse, float limbSwing, float limbSwingAmount,
                           float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
            if (HorseGenes.get(horse).breed != HorseBreed.SHIRE) {
                return;
            }

            poseStack.pushPose();
            // The details are a separate model layer; vanilla movement remains in control.
            VertexConsumer consumer = buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
            details.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY,
                    0.34F, 0.20F, 0.12F, 1.0F);
            poseStack.popPose();
        }
    }
}
