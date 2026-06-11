package com.huzuni.anticheat.listener;

import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.*;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.entity.Player;
import com.huzuni.anticheat.HuzuniPlugin;
import com.huzuni.anticheat.player.PlayerData;

public class PlayerListener implements Listener {
    
    private final HuzuniPlugin plugin;
    
    public PlayerListener(HuzuniPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        plugin.getPlayerManager().getOrCreatePlayerData(player);
        plugin.getLogger().info("§a[Huzuni] Player " + player.getName() + " joined - monitoring enabled");
    }
    
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        plugin.getPlayerManager().removePlayerData(player.getUniqueId());
    }
    
    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        
        if (player.hasPermission("huzuni.bypass")) {
            return;
        }
        
        PlayerData data = plugin.getPlayerManager().getPlayerData(player.getUniqueId());
        if (data == null) {
            return;
        }
        
        // Проверка дополнительных параметров при движении
        checkMovementViolations(player, data);
    }
    
    @EventHandler
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player)) {
            return;
        }
        
        Player attacker = (Player) event.getDamager();
        
        if (attacker.hasPermission("huzuni.bypass")) {
            return;
        }
        
        PlayerData data = plugin.getPlayerManager().getPlayerData(attacker.getUniqueId());
        if (data == null) {
            return;
        }
        
        // Проверка килауры (атаки с необычной дальности)
        checkReachViolations(attacker, data, event.getEntity());
    }
    
    @EventHandler
    public void onPlayerVelocity(PlayerVelocityEvent event) {
        Player player = event.getPlayer();
        
        if (player.hasPermission("huzuni.bypass")) {
            return;
        }
        
        PlayerData data = plugin.getPlayerManager().getPlayerData(player.getUniqueId());
        if (data == null) {
            return;
        }
        
        // Проверка на модификацию скорости
        double velocity = event.getVelocity().length();
        if (velocity > 2.0) {
            data.addViolation("VelocityExploit", (int)(velocity * 5));
        }
    }
    
    private void checkMovementViolations(Player player, PlayerData data) {
        // Проверяем на странные перемещения
        if (player.getNoDamageTicks() > 0 && player.getHealth() < 20) {
            // Игрок, кажется, использует hacks
        }
    }
    
    private void checkReachViolations(Player attacker, PlayerData data, org.bukkit.entity.Entity target) {
        double distance = attacker.getLocation().distance(target.getLocation());
        
        // Максимальная дальность атаки в ванили - ~5 блоков
        if (distance > 5.5) {
            data.addViolation("Killaura", 5);
        }
    }
}
