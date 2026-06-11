package com.huzuni.anticheat.player;

import org.bukkit.entity.Player;
import java.util.*;

public class PlayerManager {
    
    private final Map<UUID, PlayerData> playerDataMap = new HashMap<>();
    
    public PlayerData getOrCreatePlayerData(Player player) {
        return playerDataMap.computeIfAbsent(player.getUniqueId(), k -> new PlayerData(player));
    }
    
    public PlayerData getPlayerData(UUID uuid) {
        return playerDataMap.get(uuid);
    }
    
    public void removePlayerData(UUID uuid) {
        playerDataMap.remove(uuid);
    }
    
    public Collection<PlayerData> getAllPlayerData() {
        return playerDataMap.values();
    }
    
    public int getPlayerCount() {
        return playerDataMap.size();
    }
}
