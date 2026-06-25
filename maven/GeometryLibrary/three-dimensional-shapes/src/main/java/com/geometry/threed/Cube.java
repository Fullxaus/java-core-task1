package com.geometry.threed;

public class Cube implements Shape3D {

    private final double side;

    public Cube(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона куба должна быть положительной");
        }
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    @Override
    public String getName() {
        return "Cube";
    }

    @Override
    public double getVolume() {
        return side * side * side;
    }

    @Override
    public double getSurfaceArea() {
        return 6 * side * side;
    }
}
