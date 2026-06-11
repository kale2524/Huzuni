package com.huzuni.anticheat.command;

import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import com.huzuni.anticheat.HuzuniPlugin;
import com.huzuni.anticheat.player.PlayerData;

public class CommandHandler implements CommandExecutor {
    
    private final HuzuniPlugin plugin;
    
    public CommandHandler(HuzuniPlugin plugin) {
        this.plugin = plugin;
        
        PluginCommand cmd = plugin.getCommand("ac");
        if (cmd != null) {
            cmd.setExecutor(this);
        }
    }
    
    @Override
    public boolean onCommand(CommandSender sender, org.bukkit.command.Command cmd, String label, String[] args) {
        if (!sender.hasPermission("huzuni.admin")) {
            sender.sendMessage("§c[Huzuni] У вас нет прав для этой команды");
            return true;
        }
        
        if (args.length == 0) {
            return showHelp(sender);
        }
        
        String subCommand = args[0].toLowerCase();
        
        switch (subCommand) {
            case "reload":
                handleReload(sender);
                break;
            case "stats":
                handleStats(sender);
                break;
            case "player":
                if (args.length > 1) {
                    handlePlayerStats(sender, args[1]);
                } else {
                    sender.sendMessage("§c[Huzuni] /ac player <имя>");
                }
                break;
            case "reset":
                if (args.length > 1) {
                    handleReset(sender, args[1]);
                } else {
                    sender.sendMessage("§c[Huzuni] /ac reset <имя>");
                }
                break;
            default:
                return showHelp(sender);
        }
        
        return true;
    }
    
    private boolean showHelp(CommandSender sender) {
        sender.sendMessage("§e=== Команды Huzuni AntiCheat ===");
        sender.sendMessage("§6/ac reload §7- Перезагрузить конфиг");
        sender.sendMessage("§6/ac stats §7- Показать статистику");
        sender.sendMessage("§6/ac player <имя> §7- Информация об игроке");
        sender.sendMessage("§6/ac reset <имя> §7- Сбросить нарушения");
        return true;
    }
    
    private void handleReload(CommandSender sender) {
        plugin.getConfigManager().loadConfig();
        sender.sendMessage("§a[Huzuni] Конфиг перезагружен");
    }
    
    private void handleStats(CommandSender sender) {
        sender.sendMessage("§e=== Статистика AntiCheat ===");
        sender.sendMessage("§6Онлайн игроков: §7" + plugin.getPlayerManager().getPlayerCount());
        
        int totalViolations = 0;
        for (PlayerData data : plugin.getPlayerManager().getAllPlayerData()) {
            totalViolations += data.getViolations();
        }
        
        sender.sendMessage("§6Всего нарушений: §7" + totalViolations);
        sender.sendMessage("§6Активных проверок: §7" + plugin.getCheckManager().getChecks().size());
    }
    
    private void handlePlayerStats(CommandSender sender, String playerName) {
        for (PlayerData data : plugin.getPlayerManager().getAllPlayerData()) {
            if (data.getName().equalsIgnoreCase(playerName)) {
                sender.sendMessage("§e=== Информация об " + data.getName() + " ===");
                sender.sendMessage("§6UUID: §7" + data.getUUID());
                sender.sendMessage("§6Нарушений: §7" + data.getViolations());
                sender.sendMessage("§6Среднее: §7" + String.format("%.2f", data.getAverageViolations()));
                
                sender.sendMessage("§6Детали:");
                for (String check : data.getCheckViolations().keySet()) {
                    sender.sendMessage("§7  " + check + ": " + data.getCheckViolations().get(check));
                }
                return;
            }
        }
        
        sender.sendMessage("§c[Huzuni] Игрок не найден");
    }
    
    private void handleReset(CommandSender sender, String playerName) {
        for (PlayerData data : plugin.getPlayerManager().getAllPlayerData()) {
            if (data.getName().equalsIgnoreCase(playerName)) {
                data.resetViolations();
                sender.sendMessage("§a[Huzuni] Нарушения " + playerName + " сброшены");
                return;
            }
        }
        
        sender.sendMessage("§c[Huzuni] Игрок не найден");
    }
}
