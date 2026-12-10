package ru.geometrylib;

public class Cube implements Shape3D{
    private final double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double calculateVolume() {
        return Math.pow(side, 3);
    }

    @Override
    public double calculateSurfaceArea() {
        return 6 * Math.pow(side, 2);
    }
}
