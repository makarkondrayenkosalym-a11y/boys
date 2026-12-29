package com.makarkondrayenkosalym.boys.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.resources.ResourceLocation;

public final class HomelanderCapeModel {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation("boys", "homelander_cape"), "main");

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        mesh.getRoot().addOrReplaceChild(
                "cape",
                CubeListBuilder.create().texOffs(0, 0)
                        // The cape begins exactly at the back of the shoulders and hangs down.
                        .addBox(-5.0F, 0.0F, 2.15F, 10.0F, 16.0F, 0.8F),
                PartPose.ZERO
        );
        return LayerDefinition.create(mesh, 64, 32);
    }

    private HomelanderCapeModel() {
    }
}
