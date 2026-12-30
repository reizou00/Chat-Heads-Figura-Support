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
import dzwdz.chat_heads.ChatHeads;
import dzwdz.chat_heads.HeadData;
import dzwdz.chat_heads.mixininterface.HeadRenderable;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.client.gui.components.ChatComponent$1")
public class ChatComponentInnerMixin {

    @Inject(
            method = "accept",
            at = @At("HEAD")
    )
    private void chatHeadsFiguraSupport$renderFiguraHead(GuiMessage.Line line, int lineIndex, float alpha, CallbackInfo ci) {
        if (line != null) {

            ChatComponent chatComponent = Minecraft.getInstance().gui.hud.getChat();
            if (chatComponent instanceof ChatHeadsChatComponent access) {

                Minecraft mc = access.chatHeadsFiguraSupport$getMinecraft();

                // 描画位置を取得するために...
                float scale = (float)this.chatHeadsFiguraSupport$getScale(mc);
                final int lineHeight = mc.font.lineHeight;
                double chatLineSpacing = mc.options.chatLineSpacing().get();
                int screenHeight = ChatHeadsFiguraSupport.guiGraphics.guiHeight();
                final int chatBottom = Mth.floor((float)(screenHeight - 40) / scale);
                final int entryHeight = (int)((double)lineHeight * (chatLineSpacing + 1.0));
                int entryBottom = chatBottom - lineIndex * entryHeight;
                int entryTop = entryBottom - entryHeight;

                HeadData data = ((HeadRenderable) (Object) line)
                        .chatheads$getHeadData();

                PlayerInfo playerInfo = data.playerInfo();

                final float textOpacity = (mc.options.chatOpacity().get()).floatValue() * 0.9F + 0.1F;

                if (playerInfo != null) {
                    ChatHeads.renderChatHead(
                            ChatHeadsFiguraSupport.guiGraphics,
                            ChatHeads.headWidth() - 4,
                            entryTop + 2,
                            playerInfo,
                            alpha * textOpacity

                    );
                }
            }
        }
    }

    @Unique
    private double chatHeadsFiguraSupport$getScale(Minecraft mc) {
        return mc.options.chatScale().get();
    }
}
