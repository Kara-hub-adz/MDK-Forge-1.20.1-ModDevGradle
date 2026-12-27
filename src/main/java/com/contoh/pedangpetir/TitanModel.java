package com.contoh.pedangpetir;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class TitanModel extends HierarchicalModel<TitanHampa> {
    private final ModelPart root;

    public TitanModel(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition buat() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        r.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 40).addBox(-8F, -4F, -6F, 16, 12, 20)
                .texOffs(0, 40).addBox(-6F, -8F, -6F, 12, 4, 10)
                .texOffs(0, 40).addBox(-1F, -8F, -4F, 2, 5, 3)
                .texOffs(0, 40).addBox(-1F, -8F, 1F, 2, 5, 3)
                .texOffs(0, 40).addBox(-1F, -4F, 6F, 2, 5, 3)
                .texOffs(0, 40).addBox(-1F, -4F, 11F, 2, 5, 3),
                PartPose.offset(0F, 0F, 0F));
        r.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 40).addBox(-8F, -4F, -6F, 16, 12, 20)
                .texOffs(0, 40).addBox(-6F, -8F, -6F, 12, 4, 10)
                .texOffs(0, 40).addBox(-1F, -8F, -4F, 2, 5, 3)
                .texOffs(0, 40).addBox(-1F, -8F, 1F, 2, 5, 3)
                .texOffs(0, 40).addBox(-1F, -4F, 6F, 2, 5, 3)
                .texOffs(0, 40).addBox(-1F, -4F, 11F, 2, 5, 3)
                .texOffs(0, 40).addBox(-9F, -4F, -3F, 1, 9, 2)
                .texOffs(0, 40).addBox(-9F, -4F, 1F, 1, 9, 2)
                .texOffs(0, 40).addBox(-9F, -4F, 5F, 1, 9, 2)
                .texOffs(0, 40).addBox(8F, -4F, -3F, 1, 9, 2)
                .texOffs(0, 40).addBox(8F, -4F, 1F, 1, 9, 2)
                .texOffs(0, 40).addBox(8F, -4F, 5F, 1, 9, 2)
                .texOffs(0, 40).addBox(-1F, -15F, -5F, 2, 7, 2)
                .texOffs(0, 40).addBox(-1F, -12F, 2F, 2, 8, 2)
                .texOffs(0, 40).addBox(-1F, -10F, 8F, 2, 6, 2)
                .texOffs(0, 40).addBox(-1F, -8F, 12F, 2, 4, 2),
                PartPose.offset(0F, 0F, 0F));
        r.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-8F, -4F, -6F, 16, 12, 20)
                .texOffs(72, 0).addBox(-6F, -8F, -6F, 12, 4, 10)
                .texOffs(116, 0).addBox(-1F, -8F, -4F, 2, 5, 3)
                .texOffs(126, 0).addBox(-1F, -8F, 1F, 2, 5, 3)
                .texOffs(136, 0).addBox(-1F, -4F, 6F, 2, 5, 3)
                .texOffs(146, 0).addBox(-1F, -4F, 11F, 2, 5, 3)
                .texOffs(156, 0).addBox(-9F, -4F, -3F, 1, 9, 2)
                .texOffs(162, 0).addBox(-9F, -4F, 1F, 1, 9, 2)
                .texOffs(168, 0).addBox(-9F, -4F, 5F, 1, 9, 2)
                .texOffs(174, 0).addBox(8F, -4F, -3F, 1, 9, 2)
                .texOffs(180, 0).addBox(8F, -4F, 1F, 1, 9, 2)
                .texOffs(186, 0).addBox(8F, -4F, 5F, 1, 9, 2)
                .texOffs(192, 0).addBox(-1F, -15F, -5F, 2, 7, 2)
                .texOffs(200, 0).addBox(-1F, -12F, 2F, 2, 8, 2)
                .texOffs(208, 0).addBox(-1F, -10F, 8F, 2, 6, 2)
                .texOffs(216, 0).addBox(-1F, -8F, 12F, 2, 4, 2),
                PartPose.offset(0F, 0F, 0F));
        PartDefinition head = r.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(224, 0).addBox(-3F, -7F, -7F, 6, 9, 9)
                .texOffs(254, 0).addBox(-5F, -12F, -16F, 10, 8, 11)
                .texOffs(296, 0).addBox(-3F, -9F, -22F, 6, 5, 6)
                .texOffs(320, 0).addBox(-6F, -15F, -9F, 2, 4, 3)
                .texOffs(330, 0).addBox(-6F, -18F, -7F, 2, 3, 5)
                .texOffs(344, 0).addBox(4F, -15F, -9F, 2, 4, 3)
                .texOffs(354, 0).addBox(4F, -18F, -7F, 2, 3, 5)
                .texOffs(368, 0).addBox(-3F, -4F, -21F, 1, 2, 1)
                .texOffs(372, 0).addBox(-3F, -4F, -18F, 1, 2, 1)
                .texOffs(376, 0).addBox(2F, -4F, -21F, 1, 2, 1)
                .texOffs(380, 0).addBox(2F, -4F, -18F, 1, 2, 1)
                .texOffs(384, 0).addBox(-3F, -4F, -21F, 1, 5, 1)
                .texOffs(388, 0).addBox(2F, -4F, -21F, 1, 5, 1)
                .texOffs(392, 0).addBox(-1F, -16F, -15F, 2, 5, 2)
                .texOffs(400, 0).addBox(-9F, -13F, -9F, 4, 2, 2)
                .texOffs(412, 0).addBox(5F, -13F, -9F, 4, 2, 2),
                PartPose.offset(0F, -4F, -6F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(424, 0).addBox(-4F, 1F, -13F, 8, 3, 12)
                .texOffs(464, 0).addBox(-3F, -1F, -12F, 1, 2, 1)
                .texOffs(468, 0).addBox(-3F, -1F, -9F, 1, 2, 1)
                .texOffs(472, 0).addBox(2F, -1F, -12F, 1, 2, 1)
                .texOffs(476, 0).addBox(2F, -1F, -9F, 1, 2, 1)
                .texOffs(480, 0).addBox(-4F, -3F, -12F, 1, 4, 1)
                .texOffs(484, 0).addBox(3F, -3F, -12F, 1, 4, 1)
                .texOffs(488, 0).addBox(-2F, 0F, -13F, 1, 1, 1)
                .texOffs(492, 0).addBox(1F, 0F, -13F, 1, 1, 1),
                PartPose.offset(0F, -4F, -8F));
        r.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(0, 32).addBox(-4F, -3F, 0F, 8, 8, 9)
                .texOffs(34, 32).addBox(-3F, -1F, 9F, 6, 6, 9)
                .texOffs(64, 32).addBox(-2F, 1F, 18F, 4, 4, 9)
                .texOffs(90, 32).addBox(-1F, -3F, 26F, 2, 10, 5)
                .texOffs(104, 32).addBox(-1F, -8F, 2F, 2, 5, 2)
                .texOffs(112, 32).addBox(-1F, -8F, 11F, 2, 5, 2)
                .texOffs(120, 32).addBox(-1F, -8F, 20F, 2, 5, 2),
                PartPose.offset(0F, 0F, 14F));
        r.addOrReplaceChild("legKanan", CubeListBuilder.create()
                .texOffs(128, 32).addBox(-4F, -5F, -5F, 8, 13, 11)
                .texOffs(166, 32).addBox(-3F, 8F, -2F, 6, 7, 7)
                .texOffs(192, 32).addBox(-5F, 15F, -9F, 10, 3, 13)
                .texOffs(238, 32).addBox(-4F, 16F, -12F, 2, 2, 3)
                .texOffs(248, 32).addBox(2F, 16F, -12F, 2, 2, 3),
                PartPose.offset(9F, 6F, 8F));
        r.addOrReplaceChild("armKanan", CubeListBuilder.create()
                .texOffs(258, 32).addBox(-2F, 0F, -2F, 5, 13, 5)
                .texOffs(278, 32).addBox(-3F, 13F, -6F, 7, 3, 8)
                .texOffs(308, 32).addBox(-2F, 14F, -9F, 1, 2, 3)
                .texOffs(316, 32).addBox(2F, 14F, -9F, 1, 2, 3)
                .texOffs(324, 32).addBox(-2F, 15F, -11F, 1, 2, 5)
                .texOffs(336, 32).addBox(0F, 15F, -11F, 1, 2, 5)
                .texOffs(348, 32).addBox(2F, 15F, -11F, 1, 2, 5),
                PartPose.offset(9F, 2F, -4F));
        r.addOrReplaceChild("wingKanan", CubeListBuilder.create()
                .texOffs(360, 32).addBox(0F, -7F, 0F, 11, 3, 3)
                .texOffs(388, 32).addBox(10F, -13F, 0F, 11, 3, 3)
                .texOffs(416, 32).addBox(20F, -18F, 0F, 13, 2, 2)
                .texOffs(446, 32).addBox(0F, -4F, 1F, 10, 17, 0)
                .texOffs(466, 32).addBox(10F, -10F, 1F, 5, 20, 0)
                .texOffs(476, 32).addBox(15F, -10F, 1F, 5, 13, 0)
                .texOffs(486, 32).addBox(20F, -16F, 1F, 5, 21, 0)
                .texOffs(496, 32).addBox(25F, -16F, 1F, 5, 13, 0)
                .texOffs(506, 32).addBox(30F, -16F, 1F, 3, 19, 0),
                PartPose.offset(7F, -6F, 0F));
        r.addOrReplaceChild("legKiri", CubeListBuilder.create()
                .texOffs(0, 56).addBox(-4F, -5F, -5F, 8, 13, 11)
                .texOffs(38, 56).addBox(-3F, 8F, -2F, 6, 7, 7)
                .texOffs(64, 56).addBox(-5F, 15F, -9F, 10, 3, 13)
                .texOffs(110, 56).addBox(2F, 16F, -12F, 2, 2, 3)
                .texOffs(120, 56).addBox(-4F, 16F, -12F, 2, 2, 3),
                PartPose.offset(-9F, 6F, 8F));
        r.addOrReplaceChild("armKiri", CubeListBuilder.create()
                .texOffs(130, 56).addBox(-3F, 0F, -2F, 5, 13, 5)
                .texOffs(150, 56).addBox(-4F, 13F, -6F, 7, 3, 8)
                .texOffs(180, 56).addBox(1F, 14F, -9F, 1, 2, 3)
                .texOffs(188, 56).addBox(-3F, 14F, -9F, 1, 2, 3)
                .texOffs(196, 56).addBox(-2F, 15F, -11F, 1, 2, 5)
                .texOffs(208, 56).addBox(0F, 15F, -11F, 1, 2, 5)
                .texOffs(220, 56).addBox(2F, 15F, -11F, 1, 2, 5),
                PartPose.offset(-9F, 2F, -4F));
        r.addOrReplaceChild("wingKiri", CubeListBuilder.create()
                .texOffs(232, 56).addBox(-11F, -7F, 0F, 11, 3, 3)
                .texOffs(260, 56).addBox(-21F, -13F, 0F, 11, 3, 3)
                .texOffs(288, 56).addBox(-33F, -18F, 0F, 13, 2, 2)
                .texOffs(318, 56).addBox(-10F, -4F, 1F, 10, 17, 0)
                .texOffs(338, 56).addBox(-15F, -10F, 1F, 5, 20, 0)
                .texOffs(348, 56).addBox(-20F, -10F, 1F, 5, 13, 0)
                .texOffs(358, 56).addBox(-25F, -16F, 1F, 5, 21, 0)
                .texOffs(368, 56).addBox(-30F, -16F, 1F, 5, 13, 0)
                .texOffs(378, 56).addBox(-33F, -16F, 1F, 3, 19, 0),
                PartPose.offset(-7F, -6F, 0F));
        return LayerDefinition.create(mesh, 512, 512);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(TitanHampa e, float swing, float amount, float age, float yaw, float pitch) {
        ModelPart head = root.getChild("head");
        head.yRot = yaw * Mth.DEG_TO_RAD;
        head.xRot = pitch * Mth.DEG_TO_RAD;
        head.getChild("jaw").xRot = 0.2F + Mth.sin(age * 0.08F) * 0.2F;
        float kepak = Mth.sin(age * 0.12F) * 0.45F;
        root.getChild("wingKiri").yRot = 0.4F + kepak;
        root.getChild("wingKanan").yRot = -0.4F - kepak;
        float langkah = Mth.cos(swing * 0.6F) * amount;
        root.getChild("legKiri").xRot = langkah;
        root.getChild("legKanan").xRot = -langkah;
        root.getChild("armKiri").xRot = -langkah - 0.3F;
        root.getChild("armKanan").xRot = langkah - 0.3F;
        root.getChild("tail").yRot = Mth.sin(age * 0.07F) * 0.3F;
    }
}
