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

public final class HomelanderSkinLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation SKIN =
            new ResourceLocation("boys", "textures/entity/homelander_skin.png");

    private final PlayerModel<AbstractClientPlayer> skinModel;

    public HomelanderSkinLayer(
            RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent,
            ModelPart classicPlayerRoot
    ) {
        super(parent);
        // Keep the Homelander silhouette consistent for both Steve and Alex player renderers.
        this.skinModel = new PlayerModel<>(classicPlayerRoot, false);
    }

    private static boolean wearsFullSet(AbstractClientPlayer player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.HOMELANDER_HELMET.get())
                && player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.HOMELANDER_CHESTPLATE.get())
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.HOMELANDER_LEGGINGS.get())
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.HOMELANDER_BOOTS.get());
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                       float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!wearsFullSet(player) || player.isInvisible() || player.isSpectator()) {
            return;
        }

        skinModel.prepareMobModel(player, limbSwing, limbSwingAmount, partialTick);
        skinModel.setupAnim(player, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);

        poseStack.pushPose();
        // Slightly inflate the custom skin shell to cover the vanilla armor without z-fighting.
        poseStack.scale(1.012F, 1.012F, 1.012F);
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(SKIN));
        skinModel.renderToBuffer(
                poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY,
                1.0F, 1.0F, 1.0F, 1.0F
        );
        poseStack.popPose();
    }
}
