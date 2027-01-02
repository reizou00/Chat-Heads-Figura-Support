package com.chat_heads_figura.config;

import com.chat_heads_figura.ChatHeadsFiguraSupport;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = ChatHeadsFiguraSupport.MOD_ID)
public class ChatHeadsFiguraConfig implements ConfigData {

    public static final boolean ENABLE_CLIPPING = true;

    @ConfigEntry.Category("rendering")
    public boolean enableClipping = ENABLE_CLIPPING;
}