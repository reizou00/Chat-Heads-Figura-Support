package com.chat_heads_figura.config;

import com.chat_heads_figura.ChatHeadsFiguraSupport;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = ChatHeadsFiguraSupport.MOD_ID)
public class ChatHeadsFiguraConfig implements ConfigData {
    @ConfigEntry.Category("rendering")
    public boolean enableClipping = true;
}