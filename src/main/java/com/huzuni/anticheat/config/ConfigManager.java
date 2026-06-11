package com.huzuni.anticheat.config;

import com.huzuni.anticheat.HuzuniPlugin;
import org.bukkit.configuration.file.FileConfiguration;

public class ConfigManager {
    
    private final HuzuniPlugin plugin;
    private FileConfiguration config;
    
    public ConfigManager(HuzuniPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void loadConfig() {
        plugin.saveDefaultConfig();
        config = plugin.getConfig();
        
        // Загружаем значения по умолчанию
        setDefaults();
        
        plugin.getLogger().info("§a[Huzuni] Config loaded successfully");
    }
    
    private void setDefaults() {
        if (!config.contains("anticheat.enabled")) {
            config.set("anticheat.enabled", true);
            config.set("anticheat.violations-threshold", 50);
            config.set("anticheat.auto-ban-threshold", 100);
            config.set("anticheat.violation-decay-ticks", 200);
            config.set("anticheat.notify-admins", true);
            config.set("anticheat.log-to-file", true);
            plugin.saveConfig();
        }
    }
    
    public boolean isEnabled() {
        return config.getBoolean("anticheat.enabled", true);
    }
    
    public int getViolationsThreshold() {
        return config.getInt("anticheat.violations-threshold", 50);
    }
    
    public int getAutoBanThreshold() {
        return config.getInt("anticheat.auto-ban-threshold", 100);
    }
    
    public int getViolationDecayTicks() {
        return config.getInt("anticheat.violation-decay-ticks", 200);
    }
    
    public boolean shouldNotifyAdmins() {
        return config.getBoolean("anticheat.notify-admins", true);
    }
    
    public boolean shouldLogToFile() {
        return config.getBoolean("anticheat.log-to-file", true);
    }
}
