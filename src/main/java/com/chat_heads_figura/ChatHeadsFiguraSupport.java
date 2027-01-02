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
