/*
 * Copyright (c) 2026 reizou00
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */
package com.chat_heads_figura.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dzwdz.chat_heads.Compat;
import dzwdz.chat_heads.config.MissingClothConfigScreen;
import me.shedaniel.autoconfig.AutoConfig;

public class ChatHeadsFiguraMenu implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        // 使わせていただきますっ...
        return parent -> {
            if (Compat.isClothConfigLoaded()) {
                return AutoConfig.getConfigScreen(ChatHeadsFiguraConfig.class, parent).get();
            } else {
                return new MissingClothConfigScreen(parent);
            }
        };
    }
}
