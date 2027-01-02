/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura;

import com.chat_heads_figura.config.ChatHeadsFiguraConfig;
import dzwdz.chat_heads.Compat;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import net.fabricmc.api.ModInitializer;

public class ChatHeadsFiguraSupport implements ModInitializer {

    public static final String MOD_ID = "chat_heads_figura_support";
    public static final boolean ENABLE_CLIPPING = true;

    @Override
    public void onInitialize() {
        if(Compat.isClothConfigLoaded()) {
            AutoConfig.register(ChatHeadsFiguraConfig.class, JanksonConfigSerializer::new);
        }
    }
}
