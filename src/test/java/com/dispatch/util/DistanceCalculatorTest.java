package com.dispatch.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Distance Calculator Tests")
class DistanceCalculatorTest {
    
    @Test
    @DisplayName("Calculate distance between two points")
    void testCalculateDistance() {
        // Bangalore to Chennai coordinates
        BigDecimal bangaloreLat = new BigDecimal("12.9716");
        BigDecimal bangaloreLon = new BigDecimal("77.5946");
        BigDecimal chennaiLat = new BigDecimal("13.0827");
        BigDecimal chennaiLon = new BigDecimal("80.2707");
        
        double distance = DistanceCalculator.calculateDistance(bangaloreLat, bangaloreLon, chennaiLat, chennaiLon);
        
        assertTrue(distance > 0);
        assertTrue(distance < 1000); // Should be reasonable distance
    }
    
    @Test
    @DisplayName("Calculate distance between same point")
    void testCalculateDistanceSamePoint() {
        BigDecimal lat = new BigDecimal("12.9716");
        BigDecimal lon = new BigDecimal("77.5946");
        
        double distance = DistanceCalculator.calculateDistance(lat, lon, lat, lon);
        
        assertEquals(0.0, distance, 0.001);
    }
    
    @Test
    @DisplayName("Calculate distance between Delhi coordinates")
    void testCalculateDistanceDelhi() {
        // Connaught Place to Karol Bagh
        BigDecimal cpLat = new BigDecimal("28.6139");
        BigDecimal cpLon = new BigDecimal("77.2090");
        BigDecimal kbLat = new BigDecimal("28.7041");
        BigDecimal kbLon = new BigDecimal("77.1025");
        
        double distance = DistanceCalculator.calculateDistance(cpLat, cpLon, kbLat, kbLon);
        
        assertTrue(distance > 0);
        assertTrue(distance < 50); // Should be reasonable distance within Delhi
    }
    
    @Test
    @DisplayName("Calculate distance with negative coordinates")
    void testCalculateDistanceNegativeCoordinates() {
        // New York coordinates (negative longitude)
        BigDecimal nyLat = new BigDecimal("40.7128");
        BigDecimal nyLon = new BigDecimal("-74.0060");
        BigDecimal laLat = new BigDecimal("34.0522");
        BigDecimal laLon = new BigDecimal("-118.2437");
        
        double distance = DistanceCalculator.calculateDistance(nyLat, nyLon, laLat, laLon);
        
        assertTrue(distance > 0);
        assertTrue(distance > 3000); // Should be significant distance
    }
    
    @Test
    @DisplayName("Calculate rounded distance")
    void testCalculateDistanceRounded() {
        BigDecimal lat1 = new BigDecimal("12.9716");
        BigDecimal lon1 = new BigDecimal("77.5946");
        BigDecimal lat2 = new BigDecimal("13.0827");
        BigDecimal lon2 = new BigDecimal("80.2707");
        
        double distance = DistanceCalculator.calculateDistanceRounded(lat1, lon1, lat2, lon2);
        
        assertTrue(distance > 0);
        // Check if rounded to 2 decimal places
        String distanceStr = String.valueOf(distance);
        int decimalIndex = distanceStr.indexOf('.');
        if (decimalIndex != -1) {
            assertTrue(distanceStr.length() - decimalIndex - 1 <= 2);
        }
    }
    
    @Test
    @DisplayName("Format distance string")
    void testFormatDistance() {
        double distance = 25.678;
        String formatted = DistanceCalculator.formatDistance(distance);
        
        assertEquals("25.68 km", formatted);
    }
    
    @Test
    @DisplayName("Format distance with zero")
    void testFormatDistanceZero() {
        double distance = 0.0;
        String formatted = DistanceCalculator.formatDistance(distance);
        
        assertEquals("0.00 km", formatted);
    }
    
    @Test
    @DisplayName("Format distance with large number")
    void testFormatDistanceLarge() {
        double distance = 1234.567;
        String formatted = DistanceCalculator.formatDistance(distance);
        
        assertEquals("1234.57 km", formatted);
    }
    
    @Test
    @DisplayName("Calculate distance with null coordinates throws exception")
    void testCalculateDistanceWithNullCoordinates() {
        BigDecimal lat1 = new BigDecimal("12.9716");
        BigDecimal lon1 = new BigDecimal("77.5946");
        
        assertThrows(IllegalArgumentException.class, () -> {
            DistanceCalculator.calculateDistance(lat1, lon1, null, new BigDecimal("80.2707"));
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            DistanceCalculator.calculateDistance(null, lon1, lat1, new BigDecimal("80.2707"));
        });
    }
    
    @Test
    @DisplayName("Calculate distance with extreme coordinates")
    void testCalculateDistanceExtremeCoordinates() {
        // North Pole to South Pole
        BigDecimal northLat = new BigDecimal("90.0");
        BigDecimal northLon = new BigDecimal("0.0");
        BigDecimal southLat = new BigDecimal("-90.0");
        BigDecimal southLon = new BigDecimal("0.0");
        
        double distance = DistanceCalculator.calculateDistance(northLat, northLon, southLat, southLon);
        
        assertTrue(distance > 20000); // Should be approximately half Earth's circumference
    }
}
