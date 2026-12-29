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

public final class HomelanderCapeLayer extends RenderLayer<AbstractClientPlayer, net.minecraft.client.model.PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("boys", "textures/entity/homelander_cape.png");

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

    private static void vertex(VertexConsumer out, PoseStack.Pose pose, float x, float y, float z,
                               float u, float v, int light, float normalZ) {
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
        float phase = ageInTicks * 0.11F;
        float flap = speed * 1.55F + (player.isSprinting() ? 0.40F : 0.08F);

        poseStack.pushPose();
        getParentModel().body.translateAndRotate(poseStack);
        VertexConsumer out = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));

        // Four connected fabric panels create a lightly curved cape rather than a rigid cube.
        for (int section = 0; section < 4; section++) {
            float y0 = section * 4.0F;
            float y1 = y0 + 4.0F;
            float t0 = section / 4.0F;
            float t1 = (section + 1) / 4.0F;
            float wave0 = (float) Math.sin(phase + section * 0.55F) * 0.10F * t0;
            float wave1 = (float) Math.sin(phase + (section + 1) * 0.55F) * 0.10F * t1;
            float z0 = 2.12F + flap * t0 + wave0;
            float z1 = 2.12F + flap * t1 + wave1;
            PoseStack.Pose pose = poseStack.last();

            vertex(out, pose, -5.0F, y0, z0, 0.0F, t0, packedLight, 1.0F);
            vertex(out, pose, -5.0F, y1, z1, 0.0F, t1, packedLight, 1.0F);
            vertex(out, pose,  5.0F, y1, z1, 1.0F, t1, packedLight, 1.0F);
            vertex(out, pose,  5.0F, y0, z0, 1.0F, t0, packedLight, 1.0F);
        }

        poseStack.popPose();
    }
}
