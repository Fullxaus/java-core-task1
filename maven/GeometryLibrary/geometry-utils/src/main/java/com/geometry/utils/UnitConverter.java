package com.geometry.utils;

public final class UnitConverter {

    private UnitConverter() {
    }

    public static double centimetersToMeters(double centimeters) {
        return centimeters / 100.0;
    }

    public static double metersToCentimeters(double meters) {
        return meters * 100.0;
    }

    public static double squareCentimetersToSquareMeters(double squareCentimeters) {
        return squareCentimeters / 10_000.0;
    }
}
