/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.mixin;

import com.chat_heads_figura.interfaces.ChatHeadsAvatar;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.config.Configs;
import org.figuramc.figura.model.rendering.AvatarRenderer;
import org.figuramc.figura.model.rendering.PartFilterScheme;
import org.figuramc.figura.utils.ui.UIHelper;
import com.mojang.math.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Avatar.class)
public abstract class AvatarMixin implements ChatHeadsAvatar {

    @Shadow
    public AvatarRenderer renderer;

    @Shadow
    public boolean loaded;

    @Unique
    Avatar avatar = (Avatar) (Object) this;

    // 既存の表示ではalpha値をいじれないのでいじれるメソッドをここで決めておく
    @Unique
    @Override
    public boolean chatHeads$renderPortrait(PoseStack pose, int x, int y, int size, float modelScale, boolean upsideDown, float alpha, boolean drawShadow) {
        if (Configs.AVATAR_PORTRAIT.value && this.renderer != null && this.loaded) {
            pose.pushPose();
            pose.translate(x, y, 0d);
            pose.scale(modelScale, modelScale * (upsideDown ? 1 : -1), modelScale);
            pose.mulPose(Vector3f.XP.rotationDegrees(180f));

            UIHelper.paperdoll = true;
            UIHelper.dollScale = 16f;
            double translationX = 0.25F;
            double translationY = upsideDown ? (double) 0.0F : (double) 0.5F;
            double translationZ = 0.0F;

            // 明るさを決める
            int light;
            if (drawShadow) {
                // 近いとかぶってしまうのですこし後ろに設置。X軸を180度回転しているため、負ではなく正の値にしている。
                translationZ = 0.1F;
                // 暗くして影っぽく
                light = LightTexture.FULL_BRIGHT / 4;
            } else {
                light = LightTexture.FULL_BRIGHT;
            }

            pose.translate(translationX, translationY, translationZ);

            Lighting.setupForFlatItems();
            MultiBufferSource.BufferSource buffer = Minecraft.getInstance().renderBuffers().bufferSource();

            renderer.allowPivotParts = false;
            renderer.setupRenderer(PartFilterScheme.PORTRAIT, buffer, pose, 1f, light, alpha, OverlayTexture.NO_OVERLAY, false, false);
            int comp = renderer.renderSpecialParts();

            boolean ret = comp > 0 || avatar.headRender(pose, buffer, light, false);

            buffer.endBatch();
            pose.popPose();

            UIHelper.paperdoll = false;

            renderer.allowPivotParts = true;

            return ret;
        } else {
            return false;
        }
    }
}