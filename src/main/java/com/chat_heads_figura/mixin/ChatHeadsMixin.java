/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.mixin;

import com.chat_heads_figura.interfaces.ChatHeadsAvatar;
import dzwdz.chat_heads.ChatHeads;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.avatar.AvatarManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(ChatHeads.class)
public class ChatHeadsMixin {
    @Inject(
            method = "renderChatHead(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IILnet/minecraft/client/multiplayer/PlayerInfo;FZ)V",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private static void chatHeadsFiguraSupport$renderFiguraHead(GuiGraphicsExtractor guiGraphics, int x, int y, PlayerInfo owner, float opacity, boolean drawShadow, CallbackInfo ci) {

        int shadowOffset = drawShadow ? -1 : 0;

        UUID uuid = owner.getProfile().id();

        Avatar avatar = AvatarManager.getAvatarForPlayer(uuid);

        if (avatar == null) return;

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.level != null ?
                mc.level.getPlayerByUUID(uuid) : null;
        if (player == null) return;

        boolean upsideDown = AvatarRenderer.isPlayerUpsideDown(player);

        Identifier id = owner.getSkin().body().texturePath();

        // 影を描画
        // 現在はlightの値を変えても暗さが何故か変わらないので一旦なし
//        if (drawShadow) {
//            ((ChatHeadsAvatar) avatar).chatHeadsFiguraSupport$submitPortraitDraw(
//                    guiGraphics, id, x + 1, y, 8, 16f, upsideDown, opacity, 0);
//        }

        // 表示するデータを取得
        // 描画出来なかったら元のメソッドの動作にする。
        if (!((ChatHeadsAvatar) avatar).chatHeadsFiguraSupport$submitPortraitDraw(
                guiGraphics, id, x, y + shadowOffset, 8, 16f, upsideDown, opacity, 15728880)) return;

        // 元のメソッドはもういらへん！
        ci.cancel();
    }
}