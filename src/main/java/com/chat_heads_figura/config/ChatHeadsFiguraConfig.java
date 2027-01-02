package com.chat_heads_figura.config;

import com.chat_heads_figura.ChatHeadsFiguraSupport;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;

@Config(name = ChatHeadsFiguraSupport.MOD_ID)
public class ChatHeadsFiguraConfig implements ConfigData {
    public boolean enableClipping = true;
}