/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.gui;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import net.minecraft.resources.Identifier;
import org.figuramc.figura.avatar.Avatar;
import org.jetbrains.annotations.Nullable;

public record ChatHeadsFiguraPortraitRenderState(
        @Nullable Avatar avatar,
        @Nullable Identifier fallbackSkin,
        float modelScale,
        boolean upsideDown,
        int x0,
        int y0,
        int x1,
        int y1,
        float scale,
        @Nullable ScreenRectangle scissorArea,
        @Nullable ScreenRectangle bounds,
        float alpha,
        int light
) implements PictureInPictureRenderState {

    public ChatHeadsFiguraPortraitRenderState(
            @Nullable Avatar avatar,
            @Nullable Identifier fallbackSkin,
            float modelScale,
            boolean upsideDown,
            int x0,
            int y0,
            int x1,
            int y1,
            float scale,
            @Nullable ScreenRectangle screenRectangle,
            float alpha,
            int light
    ) {
        this(
                avatar, fallbackSkin, modelScale, upsideDown, x0, y0, x1, y1, scale, screenRectangle, PictureInPictureRenderState.getBounds(x0, y0, x1, y1, screenRectangle), alpha, light
        );
    }
}