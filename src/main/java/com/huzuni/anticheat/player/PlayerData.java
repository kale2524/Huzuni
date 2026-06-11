package com.huzuni.anticheat.player;

import org.bukkit.entity.Player;
import java.util.*;

public class PlayerData {
    
    private final UUID uuid;
    private final String name;
    private int violations = 0;
    private long lastViolation = 0;
    private Map<String, Integer> checkViolations = new HashMap<>();
    private double averageViolations = 0;
    
    public PlayerData(Player player) {
        this.uuid = player.getUniqueId();
        this.name = player.getName();
    }
    
    public UUID getUUID() {
        return uuid;
    }
    
    public String getName() {
        return name;
    }
    
    public int getViolations() {
        return violations;
    }
    
    public void addViolation(String checkName, int amount) {
        this.violations += amount;
        this.lastViolation = System.currentTimeMillis();
        checkViolations.put(checkName, checkViolations.getOrDefault(checkName, 0) + amount);
        calculateAverage();
    }
    
    public void resetViolations() {
        this.violations = 0;
        this.checkViolations.clear();
    }
    
    public Map<String, Integer> getCheckViolations() {
        return new HashMap<>(checkViolations);
    }
    
    public long getLastViolation() {
        return lastViolation;
    }
    
    public double getAverageViolations() {
        return averageViolations;
    }
    
    private void calculateAverage() {
        if (checkViolations.isEmpty()) {
            averageViolations = 0;
        } else {
            averageViolations = (double) violations / checkViolations.size();
        }
    }
}
