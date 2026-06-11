package com.huzuni.anticheat.check;

import org.bukkit.entity.Player;
import com.huzuni.anticheat.player.PlayerData;

public interface Check {
    
    /**
     * Имя проверки
     */
    String getName();
    
    /**
     * Описание проверки
     */
    String getDescription();
    
    /**
     * Выполнить проверку
     */
    void check(Player player, PlayerData data);
    
    /**
     * Включена ли проверка
     */
    boolean isEnabled();
    
    /**
     * Сложность проверки (0-3)
     */
    int getSensitivity();
}
