/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.mixin;

import com.chat_heads_figura.ChatHeadsFiguraSupport;
import com.chat_heads_figura.config.ChatHeadsFiguraConfig;
import com.chat_heads_figura.interfaces.ChatHeadsAvatar;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dzwdz.chat_heads.Compat;
import me.shedaniel.autoconfig.AutoConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.config.Configs;
import org.figuramc.figura.model.rendering.AvatarRenderer;
import org.figuramc.figura.model.rendering.PartFilterScheme;
import org.figuramc.figura.utils.ui.UIHelper;
import org.joml.Vector3f;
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

    @Unique
    private boolean enableClipping = ChatHeadsFiguraSupport.ENABLE_CLIPPING;

    // 既存の表示ではalpha値をいじれないのでいじれるメソッドをここで決めておく
    @Unique
    @Override
    public boolean chatHeads$renderPortrait(GuiGraphics gui, int x, int y, int size, float modelScale, boolean upsideDown, float alpha, boolean drawShadow) {
        if (Configs.AVATAR_PORTRAIT.value && this.renderer != null && this.loaded) {

            if(Compat.isClothConfigLoaded()) {
                this.enableClipping = AutoConfig.getConfigHolder(ChatHeadsFiguraConfig.class).getConfig().enableClipping;
            }

            // 一旦ここで描画を終わらせる、こうしないと後で切り取っちゃダメな所も切り取っちゃう
            if(this.enableClipping) gui.flush();

            PoseStack pose = gui.pose();
            pose.pushPose();
            pose.translate(x, y, (double) 0.0F);
            pose.scale(modelScale, modelScale * (float) (upsideDown ? 1 : -1), modelScale);
            pose.mulPose(Axis.XP.rotationDegrees(180.0F));

            if(this.enableClipping) {
                Vector3f pos = pose.last().pose().transformPosition(new Vector3f());

                int x1 = (int) pos.x;
                int y1 = (int) pos.y;
                int x2 = (int) pos.x + size;
                int y2 = (int) pos.y + size;

                gui.pose().pushPose();
                gui.pose().setIdentity();
                gui.enableScissor(x1, y1, x2, y2);
                gui.pose().popPose();
            }

            UIHelper.paperdoll = true;
            UIHelper.dollScale = 16.0F;
            double translationX = 0.25F;
            double translationY = upsideDown ? (double) 0.0F : (double) 0.5F;
            double translationZ = 0.0F;

            // 明るさを決める
            int light = 15728880;

            // 影を書く場合
            if (drawShadow) {
                // 近いとかぶってしまうのですこし後ろに設置。X軸を180度回転しているため、負ではなく正の値にしている。
                translationZ = 0.1F;
                // 暗くして影っぽく
                light = 3932220;
            }

            pose.translate(translationX, translationY, translationZ);

            Lighting.setupForFlatItems();
            MultiBufferSource.BufferSource buffer = Minecraft.getInstance().renderBuffers().bufferSource();

            this.renderer.allowPivotParts = false;
            this.renderer.setupRenderer(PartFilterScheme.PORTRAIT, buffer, pose, 1.0F, light, alpha, OverlayTexture.NO_OVERLAY, false, false);
            int comp = this.renderer.renderSpecialParts();

            boolean ret = comp > 0 || avatar.headRender(pose, buffer, light, false);

            buffer.endBatch();
            pose.popPose();
            if(this.enableClipping) gui.disableScissor();

            UIHelper.paperdoll = false;
            this.renderer.allowPivotParts = true;

            return ret;
        } else {
            return false;
        }
    }
}
