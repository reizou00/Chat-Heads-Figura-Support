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