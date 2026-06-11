package com.huzuni.anticheat.util;

import com.huzuni.anticheat.HuzuniPlugin;
import com.huzuni.anticheat.player.PlayerData;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {
    
    private final HuzuniPlugin plugin;
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    
    public Logger(HuzuniPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void logViolation(Player player, PlayerData data, String checkName, int violations) {
        String message = String.format(
            "[%s] %s detected %d violations for %s (Total: %d)",
            dateFormat.format(new Date()),
            checkName,
            violations,
            player.getName(),
            data.getViolations()
        );
        
        plugin.getLogger().warning(message);
        
        // Логируем в файл
        if (plugin.getConfigManager().shouldLogToFile()) {
            logToFile(message);
        }
        
        // Уведомляем админов
        if (plugin.getConfigManager().shouldNotifyAdmins()) {
            notifyAdmins(player, checkName, violations);
        }
        
        // Проверяем пороги
        checkThresholds(player, data);
    }
    
    private void logToFile(String message) {
        try (FileWriter fw = new FileWriter("plugins/Huzuni/violations.log", true)) {
            fw.write(message + "\n");
            fw.flush();
        } catch (IOException e) {
            plugin.getLogger().warning("Could not write to log file: " + e.getMessage());
        }
    }
    
    private void notifyAdmins(Player player, String checkName, int violations) {
        String message = "§e[Huzuni] §c" + player.getName() + " §e- " + checkName + " (" + violations + " нарушений)";
        
        for (Player admin : Bukkit.getOnlinePlayers()) {
            if (admin.hasPermission("huzuni.notify")) {
                admin.sendMessage(message);
            }
        }
    }
    
    private void checkThresholds(Player player, PlayerData data) {
        int violations = data.getViolations();
        int autoBanThreshold = plugin.getConfigManager().getAutoBanThreshold();
        int warnThreshold = plugin.getConfigManager().getViolationsThreshold();
        
        if (violations >= autoBanThreshold) {
            player.kickPlayer("§cВы были кикнуты за нарушение правил!");
            plugin.getLogger().info("§cПлеер " + player.getName() + " был кикнут за читерство");
        } else if (violations >= warnThreshold) {
            player.sendMessage("§c[Huzuni] Вы были предупреждены администратором");
        }
    }
}
