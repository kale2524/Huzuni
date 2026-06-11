package com.huzuni.anticheat.util;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class MathUtil {
    
    /**
     * Получить угол между двумя векторами
     */
    public static double getAngle(Vector v1, Vector v2) {
        double dotProduct = v1.dot(v2);
        double magnitude = v1.length() * v2.length();
        
        if (magnitude == 0) return 0;
        
        double cosAngle = dotProduct / magnitude;
        cosAngle = Math.max(-1, Math.min(1, cosAngle));
        
        return Math.acos(cosAngle) * 180 / Math.PI;
    }
    
    /**
     * Получить дельту между двумя локациями
     */
    public static double getDistance(Location loc1, Location loc2) {
        if (loc1.getWorld() != loc2.getWorld()) {
            return Double.MAX_VALUE;
        }
        
        double dx = loc1.getX() - loc2.getX();
        double dy = loc1.getY() - loc2.getY();
        double dz = loc1.getZ() - loc2.getZ();
        
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
    
    /**
     * Проверить вероятность
     */
    public static boolean isLikelyFalsePositive(double probability) {
        return Math.random() < probability;
    }
}
