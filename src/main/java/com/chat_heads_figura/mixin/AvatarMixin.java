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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.config.Configs;
import org.figuramc.figura.mixin.gui.GuiGraphicsExtractorAccessor;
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
    public boolean chatHeadsFiguraSupport$submitPortraitDraw(GuiGraphicsExtractor gui, Identifier fallback, int x, int y, int size, float modelScale, boolean upsideDown, float alpha, int light) {
        if (!Configs.AVATAR_PORTRAIT.value || avatar.renderer == null || !loaded)
            return false;

        Matrix3x2fStack pose = gui.pose();
        pose.pushMatrix();
        pose.translate(x, y);
        pose.rotate((float) Math.PI);

        Vector2f pos = pose.transformPosition(new Vector2f());

        int x1 = (int) pos.x;
        int y1 = (int) pos.y;
        int x2 = (int) pos.x + size;
        int y2 = (int) pos.y + size;

        gui.pose().pushMatrix();
        gui.pose().identity();
        gui.enableScissor(x1, y1, x2, y2);
        gui.pose().popMatrix();

        pose.translate(0.25F, (float)(upsideDown ? (double)0.0F : (double)0.5F));

        GuiGraphicsExtractorAccessor accessor = (GuiGraphicsExtractorAccessor) gui;
        ChatHeadsFiguraPortraitRenderState state = new ChatHeadsFiguraPortraitRenderState(avatar, fallback, modelScale, upsideDown, x1, y1, x2, y2, (float)size, accessor.figura$getScissorStack().peek(), alpha, light);
        gui.fill(x1, y1, x2, y2, -1);
        accessor.figura$getRenderState().addPicturesInPictureState(state);
        gui.pose().popMatrix();

        gui.disableScissor();
        return true;
    }


    @Unique
    @Override
    public boolean chatHeadsFiguraSupport$renderHeadForPortrait(SubmitNodeCollector submitNodeCollector, PoseStack stack, int light, float modelScale, boolean upsideDown, float alpha) {
        stack.pushPose();
        stack.scale(2.0F, 2.0F, 2.0F);
        avatar.renderer.allowPivotParts = false;
        UIHelper.paperdoll = true;
        UIHelper.dollScale = 16.0F;
        avatar.renderer.setupRenderer(PartFilterScheme.PORTRAIT, submitNodeCollector, stack, 1.0F, light, alpha, OverlayTexture.NO_OVERLAY, false, false, 0);
        int comp = avatar.renderer.renderSpecialParts();
        boolean ret = comp > 0 || avatar.headRender(stack, submitNodeCollector, light, false);
        stack.popPose();
        UIHelper.paperdoll = false;
        avatar.renderer.allowPivotParts = true;
        return ret;
    }
}
