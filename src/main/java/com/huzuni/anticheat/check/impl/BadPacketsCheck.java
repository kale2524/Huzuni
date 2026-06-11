package com.huzuni.anticheat.check.impl;

import org.bukkit.entity.Player;
import com.huzuni.anticheat.check.Check;
import com.huzuni.anticheat.player.PlayerData;

public class BadPacketsCheck implements Check {
    
    @Override
    public String getName() {
        return "BadPackets";
    }
    
    @Override
    public String getDescription() {
        return "Detects malformed game packets";
    }
    
    @Override
    public void check(Player player, PlayerData data) {
        // Проверяем на плохо сформированные пакеты
        // Базовая проверка невозможна без ProtocolLib
    }
    
    @Override
    public boolean isEnabled() {
        return false; // Нужен ProtocolLib для полной функциональности
    }
    
    @Override
    public int getSensitivity() {
        return 1;
    }
}
