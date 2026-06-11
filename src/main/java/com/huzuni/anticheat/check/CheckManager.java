package com.huzuni.anticheat.check;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.Bukkit;
import com.huzuni.anticheat.HuzuniPlugin;
import com.huzuni.anticheat.player.PlayerData;
import com.huzuni.anticheat.check.impl.*;
import org.bukkit.entity.Player;
import java.util.*;

public class CheckManager {
    
    private final HuzuniPlugin plugin;
    private final List<Check> checks = new ArrayList<>();
    
    public CheckManager(HuzuniPlugin plugin) {
        this.plugin = plugin;
        registerChecks();
        startCheckTask();
    }
    
    private void registerChecks() {
        // Регистрируем все проверки
        checks.add(new AimbotCheck());
        checks.add(new SpeedCheck());
        checks.add(new KillauraCheck());
        checks.add(new NoFallCheck());
        checks.add(new FlightCheck());
        checks.add(new BadPacketsCheck());
        
        plugin.getLogger().info("§a[Huzuni] Registered " + checks.size() + " anticheat checks");
    }
    
    private void startCheckTask() {
        Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.hasPermission("huzuni.bypass")) {
                    continue;
                }
                
                PlayerData data = plugin.getPlayerManager().getOrCreatePlayerData(player);
                
                for (Check check : checks) {
                    if (check.isEnabled()) {
                        check.check(player, data);
                    }
                }
            }
        }, 0, 1);
    }
    
    public List<Check> getChecks() {
        return new ArrayList<>(checks);
    }
    
    public Check getCheckByName(String name) {
        return checks.stream()
            .filter(c -> c.getName().equalsIgnoreCase(name))
            .findFirst()
            .orElse(null);
    }
}
