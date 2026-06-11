package com.huzuni.anticheat.check.impl;

import org.bukkit.entity.Player;
import org.bukkit.GameMode;
import com.huzuni.anticheat.check.Check;
import com.huzuni.anticheat.player.PlayerData;

public class FlightCheck implements Check {
    
    @Override
    public String getName() {
        return "Flight";
    }
    
    @Override
    public String getDescription() {
        return "Detects flight hacks";
    }
    
    @Override
    public void check(Player player, PlayerData data) {
        // Проверяем летает ли игрок когда не должен
        if (player.getGameMode() == GameMode.SURVIVAL || player.getGameMode() == GameMode.ADVENTURE) {
            if (!player.isOnGround() && player.getVelocity().getY() == 0 && player.getFallDistance() == 0) {
                // Вероятно летает
                if (Math.random() < 0.1) {
                    data.addViolation(getName(), 2);
                }
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return true;
    }
    
    @Override
    public int getSensitivity() {
        return 3;
    }
}
