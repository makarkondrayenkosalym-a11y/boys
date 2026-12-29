package com.makarkondrayenkosalym.boys.client;

import com.makarkondrayenkosalym.boys.BoysMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;

public final class HomelanderHairModel {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(BoysMod.MOD_ID, "homelander_hair"), "main");

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition hair = root.addOrReplaceChild("hair", CubeListBuilder.create(), PartPose.ZERO);

        // Low-profile swept-back cap that follows the player's head instead of replacing their face.
        hair.addOrReplaceChild(
                "crown",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.5F, -9.0F, -4.5F, 9.0F, 2.5F, 9.0F),
                PartPose.ZERO
        );

        // Raised forelock gives the silhouette a recognisable quiff without a giant square helmet.
        hair.addOrReplaceChild(
                "swept_front",
                CubeListBuilder.create()
                        .texOffs(0, 12)
                        .addBox(-2.8F, -2.0F, -1.0F, 5.6F, 2.8F, 4.5F),
                PartPose.offsetAndRotation(0.0F, -8.0F, -3.8F, -0.28F, 0.0F, 0.08F)
        );

        hair.addOrReplaceChild(
                "left_sideburn",
                CubeListBuilder.create()
                        .texOffs(36, 0)
                        .addBox(-1.0F, -1.0F, -1.5F, 1.8F, 5.0F, 4.0F),
                PartPose.offset(-4.15F, -6.5F, -1.4F)
        );

        hair.addOrReplaceChild(
                "right_sideburn",
                CubeListBuilder.create()
                        .texOffs(36, 10)
                        .addBox(-0.8F, -1.0F, -1.5F, 1.8F, 5.0F, 4.0F),
                PartPose.offset(4.15F, -6.5F, -1.4F)
        );

        hair.addOrReplaceChild(
                "back_sweep",
                CubeListBuilder.create()
                        .texOffs(36, 20)
                        .addBox(-4.0F, -1.0F, 0.0F, 8.0F, 2.5F, 2.0F),
                PartPose.offset(0.0F, -7.3F, 3.1F)
        );

        return LayerDefinition.create(mesh, 64, 32);
    }

    private HomelanderHairModel() {
    }
}
