package com.dispatch.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DistanceCalculator {
    
    private static final double EARTH_RADIUS_KM = 6371.0;
    
    /**
     * Calculate the Haversine distance between two points on Earth
     * @param lat1 Latitude of first point
     * @param lon1 Longitude of first point
     * @param lat2 Latitude of second point
     * @param lon2 Longitude of second point
     * @return Distance in kilometers
     */
    public static double calculateDistance(BigDecimal lat1, BigDecimal lon1, 
                                        BigDecimal lat2, BigDecimal lon2) {
        if (lat1 == null || lon1 == null || lat2 == null || lon2 == null) {
            throw new IllegalArgumentException("Coordinates cannot be null");
        }
        
        double lat1Rad = Math.toRadians(lat1.doubleValue());
        double lon1Rad = Math.toRadians(lon1.doubleValue());
        double lat2Rad = Math.toRadians(lat2.doubleValue());
        double lon2Rad = Math.toRadians(lon2.doubleValue());
        
        double deltaLat = lat2Rad - lat1Rad;
        double deltaLon = lon2Rad - lon1Rad;
        
        double a = Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2) +
                   Math.cos(lat1Rad) * Math.cos(lat2Rad) *
                   Math.sin(deltaLon / 2) * Math.sin(deltaLon / 2);
        
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        
        return EARTH_RADIUS_KM * c;
    }
    
    /**
     * Calculate the Haversine distance between two points on Earth
     * @param lat1 Latitude of first point
     * @param lon1 Longitude of first point
     * @param lat2 Latitude of second point
     * @param lon2 Longitude of second point
     * @return Distance in kilometers, rounded to 2 decimal places
     */
    public static double calculateDistanceRounded(BigDecimal lat1, BigDecimal lon1, 
                                                BigDecimal lat2, BigDecimal lon2) {
        double distance = calculateDistance(lat1, lon1, lat2, lon2);
        return BigDecimal.valueOf(distance)
                       .setScale(2, RoundingMode.HALF_UP)
                       .doubleValue();
    }
    
    /**
     * Format distance as a string with "km" unit
     * @param distance Distance in kilometers
     * @return Formatted distance string
     */
    public static String formatDistance(double distance) {
        return String.format("%.2f km", distance);
    }
}
