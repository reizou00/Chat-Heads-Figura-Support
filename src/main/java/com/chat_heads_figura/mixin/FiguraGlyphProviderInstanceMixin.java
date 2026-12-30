/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.mixin;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.avatar.AvatarManager;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;
import java.util.function.Supplier;

@Mixin(targets = "net/minecraft/client/gui/font/PlayerGlyphProvider$Instance")
public abstract class FiguraGlyphProviderInstanceMixin {

    @Shadow
    public abstract Supplier<PlayerSkinRenderCache.RenderInfo> skin();

    // 処理の順番的に、ここで描画処理を行ってしまうと描画できないので元の描画処理のキャンセルだけ行う
    @Inject(
            method = "renderSprite",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/font/PlayerGlyphProvider$Instance;renderQuad(Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/vertex/VertexConsumer;IFFFFFIFFIIII)V"
            ),
            cancellable = true)
    public void chatHeadsFiguraSupport$cancelRender(Matrix4fc pose, VertexConsumer buffer, int packedLightCoords, float offsetX, float offsetY, float z, int color, CallbackInfo ci) {
        UUID uuid = skin().get().gameProfile().id();

        Avatar avatar = AvatarManager.getAvatarForPlayer(uuid);

        if (avatar != null) {
            // 処理をキャンセル
            ci.cancel();
        }
    }
}