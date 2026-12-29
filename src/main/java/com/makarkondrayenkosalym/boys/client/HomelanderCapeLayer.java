package com.makarkondrayenkosalym.boys.client;

import com.makarkondrayenkosalym.boys.registry.ModItems;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

/** A flowing, flared cloth cape for the complete Homelander armor set. */
public final class HomelanderCapeLayer extends RenderLayer<AbstractClientPlayer, net.minecraft.client.model.PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("boys", "textures/entity/homelander_cape.png");

    private static final int VERTICAL_SEGMENTS = 8;
    private static final int HORIZONTAL_SEGMENTS = 4;

    public HomelanderCapeLayer(
            RenderLayerParent<AbstractClientPlayer, net.minecraft.client.model.PlayerModel<AbstractClientPlayer>> parent
    ) {
        super(parent);
    }

    private static boolean wearsCapeArmor(AbstractClientPlayer player) {
        return player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.HOMELANDER_CHESTPLATE.get())
                && player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.HOMELANDER_HELMET.get())
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.HOMELANDER_LEGGINGS.get())
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.HOMELANDER_BOOTS.get());
    }

    private static void vertex(VertexConsumer out, PoseStack.Pose pose,
                               float x, float y, float z, float u, float v,
                               int light, float normalZ) {
        Matrix4f matrix = pose.pose();
        Matrix3f normal = pose.normal();
        out.vertex(matrix, x, y, z)
                .color(255, 255, 255, 255)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(normal, 0.0F, 0.0F, normalZ)
                .endVertex();
    }

    private static float capeWidth(float t) {
        // Broadens toward the hem so the cape has a natural, slightly flared silhouette.
        return 4.8F + 1.15F * t;
    }

    private static float capeDepth(float t, float s, float phase, float flap) {
        float centerBillow = (float) Math.sin(phase + t * 3.6F) * 0.24F * t;
        float edgeCurl = (float) Math.sin(phase * 0.8F + t * 4.4F + s * 3.0F)
                * 0.14F * Math.abs(s - 0.5F) * t;
        float fabricWave = (float) Math.sin(s * 12.0F + phase + t * 2.2F) * 0.045F * t;
        return 2.08F + flap * t + centerBillow + edgeCurl + fabricWave;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                       float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!wearsCapeArmor(player) || player.isInvisible() || player.isSpectator()) {
            return;
        }

        double dx = player.getDeltaMovement().x;
        double dz = player.getDeltaMovement().z;
        float speed = (float) Math.min(1.0D, Math.sqrt(dx * dx + dz * dz) * 5.0D);
        float phase = ageInTicks * 0.095F;
        float flap = speed * 1.35F + (player.isSprinting() ? 0.48F : 0.10F);

        poseStack.pushPose();
        getParentModel().body.translateAndRotate(poseStack);
        VertexConsumer out = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        PoseStack.Pose pose = poseStack.last();

        // A 4x8 grid gives the fabric visible curvature and lets the hem flutter independently.
        for (int row = 0; row < VERTICAL_SEGMENTS; row++) {
            float t0 = row / (float) VERTICAL_SEGMENTS;
            float t1 = (row + 1) / (float) VERTICAL_SEGMENTS;
            float y0 = t0 * 16.0F;
            float y1 = t1 * 16.0F;
            float width0 = capeWidth(t0);
            float width1 = capeWidth(t1);

            for (int column = 0; column < HORIZONTAL_SEGMENTS; column++) {
                float u0 = column / (float) HORIZONTAL_SEGMENTS;
                float u1 = (column + 1) / (float) HORIZONTAL_SEGMENTS;

                float x00 = (u0 - 0.5F) * width0;
                float x01 = (u0 - 0.5F) * width1;
                float x10 = (u1 - 0.5F) * width1;
                float x11 = (u1 - 0.5F) * width0;
                float z00 = capeDepth(t0, u0, phase, flap);
                float z01 = capeDepth(t1, u0, phase, flap);
                float z10 = capeDepth(t1, u1, phase, flap);
                float z11 = capeDepth(t0, u1, phase, flap);

                vertex(out, pose, x00, y0, z00, u0, t0, packedLight, 1.0F);
                vertex(out, pose, x01, y1, z01, u0, t1, packedLight, 1.0F);
                vertex(out, pose, x10, y1, z10, u1, t1, packedLight, 1.0F);
                vertex(out, pose, x11, y0, z11, u1, t0, packedLight, 1.0F);
            }
        }

        poseStack.popPose();
    }
}
