package com.huzuni.anticheat.check.impl;

import org.bukkit.entity.Player;
import com.huzuni.anticheat.check.Check;
import com.huzuni.anticheat.player.PlayerData;

public class SpeedCheck implements Check {
    
    private static final double MAX_SPEED = 0.6;
    
    @Override
    public String getName() {
        return "Speed";
    }
    
    @Override
    public String getDescription() {
        return "Detects speed hacks";
    }
    
    @Override
    public void check(Player player, PlayerData data) {
        double speed = player.getVelocity().length();
        
        // Максимальная скорость игрока в ваниле
        if (speed > MAX_SPEED && player.isOnGround() && !player.isFlying()) {
            data.addViolation(getName(), (int)(speed * 10));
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
