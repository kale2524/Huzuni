package com.huzuni.anticheat;

import org.bukkit.plugin.java.JavaPlugin;
import com.huzuni.anticheat.check.CheckManager;
import com.huzuni.anticheat.player.PlayerManager;
import com.huzuni.anticheat.command.CommandHandler;
import com.huzuni.anticheat.listener.PlayerListener;
import com.huzuni.anticheat.config.ConfigManager;

public class HuzuniPlugin extends JavaPlugin {
    
    private static HuzuniPlugin instance;
    private CheckManager checkManager;
    private PlayerManager playerManager;
    private ConfigManager configManager;
    
    @Override
    public void onEnable() {
        instance = this;
        
        getLogger().info("§a[Huzuni] Loading AntiCheat System...");
        
        // Загружаем конфиг
        configManager = new ConfigManager(this);
        configManager.loadConfig();
        
        // Инициализируем менеджеры
        playerManager = new PlayerManager();
        checkManager = new CheckManager(this);
        
        // Регистрируем слушатели
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        
        // Регистрируем команды
        new CommandHandler(this);
        
        getLogger().info("§a[Huzuni] AntiCheat System loaded successfully!");
    }
    
    @Override
    public void onDisable() {
        getLogger().info("§c[Huzuni] AntiCheat System disabled!");
    }
    
    public static HuzuniPlugin getInstance() {
        return instance;
    }
    
    public CheckManager getCheckManager() {
        return checkManager;
    }
    
    public PlayerManager getPlayerManager() {
        return playerManager;
    }
    
    public ConfigManager getConfigManager() {
        return configManager;
    }
}
