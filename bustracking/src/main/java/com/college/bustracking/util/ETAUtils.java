package com.college.bustracking.util;


public class ETAUtils {

    // distance in meters, speed in km/h → returns ETA in seconds
    public static long calculateETA(double distanceMeters, double speedKmh) {
        if (speedKmh <= 1.0) return -1; // bus stopped
        double speedMs = speedKmh / 3.6; // convert km/h → m/s
        return (long) (distanceMeters / speedMs);
    }

    public static String formatETA(long seconds) {
        if (seconds < 0) return "Stopped";
        long minutes = seconds / 60;
        if (minutes < 1) return "Arriving";
        return minutes + " min";
    }
}
