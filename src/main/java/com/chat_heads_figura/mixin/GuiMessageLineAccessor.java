/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.mixin;

import dzwdz.chat_heads.HeadData;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GuiMessage.Line.class)
public interface GuiMessageLineAccessor {

    // ChatHeads本体側でsetterが実装されていないのでAccessorで変更出来るようにする。
    @Accessor(value = "chatheads$headData", remap = false) // IDEで見ているキミ！エラーが出ているように見えるだろう！？でもな！動けばよかろうなのだ！！！
    void chatHeadsFiguraSupport$setHeadData(HeadData data);
}