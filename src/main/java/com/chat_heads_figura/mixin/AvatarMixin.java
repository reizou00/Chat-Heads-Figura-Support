/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.mixin;

import com.chat_heads_figura.gui.ChatHeadsFiguraPortraitRenderState;
import com.chat_heads_figura.interfaces.ChatHeadsAvatar;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.config.Configs;
import org.figuramc.figura.mixin.gui.GuiGraphicsAccessor;
import org.figuramc.figura.model.rendering.PartFilterScheme;
import org.figuramc.figura.utils.ui.UIHelper;
import org.joml.Matrix3x2fStack;
import org.joml.Vector2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Avatar.class)
public abstract class AvatarMixin implements ChatHeadsAvatar {

    @Shadow
    public boolean loaded;

    @Unique
    Avatar avatar = (Avatar) (Object) this;

    // 既存の表示ではalpha値をいじれないのでいじれるメソッドをここで決めておく
    @Unique
    @Override
    public boolean chatHeadsFiguraSupport$submitPortraitDraw(GuiGraphics gui, Identifier fallback, int x, int y, int size, float modelScale, boolean upsideDown, float alpha, int light) {
        if (!Configs.AVATAR_PORTRAIT.value || avatar.renderer == null || !loaded)
            return false;

        Matrix3x2fStack pose = gui.pose();
        pose.pushMatrix();
        pose.translate(x, y);
        pose.rotate(180f * (float) (Math.PI / 180.0));

        Vector2f pos = pose.transformPosition(new Vector2f());

        int x1 = (int) pos.x;
        int y1 = (int) pos.y;
        int x2 = (int) pos.x + size;
        int y2 = (int) pos.y + size;

        gui.pose().pushMatrix();
        gui.pose().identity();
        gui.enableScissor(x1, y1, x2, y2);
        gui.pose().popMatrix();

        pose.translate((float)(4d / 16d), (float) (upsideDown ? 0 : (8d / 16d)));

        ChatHeadsFiguraPortraitRenderState state = new ChatHeadsFiguraPortraitRenderState(avatar, fallback, modelScale, upsideDown, x1, y1, x2, y2, (float)size, ((GuiGraphicsAccessor)gui).figura$getScissorStack().peek(), alpha, light);
        gui.fill(x1, y1, x2, y2, -1);
        ((GuiGraphicsAccessor)gui).figura$getRenderState().submitPicturesInPictureState(state);
        gui.pose().popMatrix();

        gui.disableScissor();

        return true;
    }


    @Unique
    @Override
    public boolean chatHeadsFiguraSupport$renderHeadForPortrait(MultiBufferSource.BufferSource buffer, PoseStack stack, int light, float modelScale, boolean upsideDown, float alpha) {
        stack.pushPose();
        stack.scale(2.0F, 2.0F, 2.0F);
        avatar.renderer.allowPivotParts = false;
        UIHelper.paperdoll = true;
        UIHelper.dollScale = 16.0F;
        avatar.renderer.setupRenderer(PartFilterScheme.PORTRAIT, buffer, stack, 1.0F, light, alpha, OverlayTexture.NO_OVERLAY, false, false);
        int comp = avatar.renderer.renderSpecialParts();
        boolean ret = comp > 0 || avatar.headRender(stack, buffer, light, false);
        stack.popPose();
        buffer.endBatch();
        UIHelper.paperdoll = false;
        avatar.renderer.allowPivotParts = true;
        return ret;
    }
}
