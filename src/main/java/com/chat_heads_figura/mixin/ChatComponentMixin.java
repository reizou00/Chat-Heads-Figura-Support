/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.mixin;

import com.chat_heads_figura.ChatHeadsFiguraSupport;
import com.chat_heads_figura.interfaces.ChatHeadsChatComponent;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dzwdz.chat_heads.HeadData;
import dzwdz.chat_heads.mixininterface.HeadRenderable;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.util.FormattedCharSequence;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public class ChatComponentMixin implements ChatHeadsChatComponent {

    @Final
    @Shadow
    Minecraft minecraft;

    @Inject(
            method = "render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V",
            at = @At("HEAD")
    )
    private void chatHeadsFiguraSupport$captureData(GuiGraphics guiGraphics, Font font, int i, int j, int k, boolean bl, boolean bl2, CallbackInfo ci) {
        ChatHeadsFiguraSupport.guiGraphics = guiGraphics;
    }

    @Inject(
            method = "render(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IIZ)V",
            at = @At("RETURN")
    )
    private void chatHeadsFiguraSupport$forgetGuiGraphics(ChatComponent.ChatGraphicsAccess chatGraphicsAccess, int screenHeight, int ticks, boolean isChatting, CallbackInfo ci) {
        ChatHeadsFiguraSupport.guiGraphics = null;
    }


    @WrapOperation(
            method = "addMessageToDisplayQueue",
            at = @At(
                    value = "NEW",
                    target = "net/minecraft/client/GuiMessage$Line"
            )
    )
    private GuiMessage.Line chatHeadsFiguraSupport$setLineData(int addedTime, FormattedCharSequence content, @Nullable GuiMessageTag tag, boolean endOfEntry, Operation<GuiMessage.Line> original, @Local(argsOnly = true) GuiMessage guiMessage) {

        GuiMessage.Line line = original.call(
                addedTime, content, tag, endOfEntry
        );

        HeadData data = ((HeadRenderable) (Object) guiMessage)
                .chatheads$getHeadData();

        ((GuiMessageLineAccessor) (Object) line)
                .chatHeadsFiguraSupport$setHeadData(data);

        return line;
    }

    @Override
    public Minecraft chatHeadsFiguraSupport$getMinecraft() {
        return this.minecraft;
    }
}
