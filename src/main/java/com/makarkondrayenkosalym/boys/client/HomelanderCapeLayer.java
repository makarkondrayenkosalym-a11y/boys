package com.makarkondrayenkosalym.boys.client;

import com.makarkondrayenkosalym.boys.registry.ModItems;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public final class HomelanderCapeLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("boys", "textures/models/armor/homelander_cape.png");

    private final ModelPart cape;

    public HomelanderCapeLayer(
            RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent,
            ModelPart capeRoot
    ) {
        super(parent);
        this.cape = capeRoot.getChild("cape");
    }

    @Override
    public void render(
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            AbstractClientPlayer player,
            float limbSwing,
            float limbSwingAmount,
            float partialTick,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (!chest.is(ModItems.HOMELANDER_CHESTPLATE.get()) || player.isInvisible()) {
            return;
        }

        double horizontalSpeed = Math.sqrt(
                player.getDeltaMovement().x * player.getDeltaMovement().x
                + player.getDeltaMovement().z * player.getDeltaMovement().z
        );
        float movementLift = (float) Math.min(0.52D, horizontalSpeed * 4.0D);
        float sprintLift = player.isSprinting() ? 0.14F : 0.0F;

        cape.xRot = 0.08F + movementLift + sprintLift;
        cape.yRot = 0.0F;
        cape.zRot = (float) Math.sin(ageInTicks * 0.075F) * (0.025F + movementLift * 0.04F);

        poseStack.pushPose();
        getParentModel().body.translateAndRotate(poseStack);
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        cape.render(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }
}
