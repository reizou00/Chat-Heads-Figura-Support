/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.config;

import com.chat_heads_figura.ChatHeadsFiguraSupport;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;

@Config(name = ChatHeadsFiguraSupport.MOD_ID)
public class ChatHeadsFiguraConfig implements ConfigData {
    public boolean enableClipping = ChatHeadsFiguraSupport.ENABLE_CLIPPING;
}