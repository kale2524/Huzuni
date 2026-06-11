package com.huzuni.anticheat.check.impl;

import org.bukkit.entity.Player;
import com.huzuni.anticheat.check.Check;
import com.huzuni.anticheat.player.PlayerData;

public class NoFallCheck implements Check {
    
    @Override
    public String getName() {
        return "NoFall";
    }
    
    @Override
    public String getDescription() {
        return "Detects no-fall damage hacks";
    }
    
    @Override
    public void check(Player player, PlayerData data) {
        // Проверяем на использование no-fall хаков
        // Anализируем падение и урон
        if (player.getFallDistance() > 4 && player.getHealth() == 20) {
            if (Math.random() < 0.05) {
                data.addViolation(getName(), 1);
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return true;
    }
    
    @Override
    public int getSensitivity() {
        return 2;
    }
}
