/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.interfaces;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Unique;

public interface ChatHeadsAvatar {
    @Unique
    boolean chatHeadsFiguraSupport$submitPortraitDraw(GuiGraphicsExtractor gui, Identifier fallback, int x, int y, int size, float modelScale, boolean upsideDown, float alpha, int light);

    @Unique
    boolean chatHeadsFiguraSupport$renderHeadForPortrait(SubmitNodeCollector submitNodeCollector, PoseStack stack, int light, float modelScale, boolean upsideDown, float alpha);
}
