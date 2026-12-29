package com.makarkondrayenkosalym.boys.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.resources.ResourceLocation;

public final class HomelanderHairModel {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation("boys", "homelander_hair"), "main");

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        mesh.getRoot().addOrReplaceChild("hair", CubeListBuilder.create()
                // Rounded cap, swept fringe, back volume and two short side locks.
                .texOffs(0, 0).addBox(-4.0F, -9.0F, -4.0F, 8.0F, 2.0F, 8.0F)
                .texOffs(0, 18).addBox(-4.0F, -7.0F, 2.0F, 8.0F, 4.0F, 2.0F)
                .texOffs(32, 0).addBox(-3.0F, -8.0F, -4.15F, 5.0F, 1.0F, 2.0F)
                .texOffs(32, 8).addBox(-4.0F, -7.0F, -3.0F, 1.0F, 4.0F, 2.0F)
                .texOffs(40, 8).addBox(3.0F, -7.0F, -3.0F, 1.0F, 4.0F, 2.0F),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 32);
    }

    private HomelanderHairModel() {
    }
}
