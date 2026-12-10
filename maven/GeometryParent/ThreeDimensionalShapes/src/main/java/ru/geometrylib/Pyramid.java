package ru.geometrylib;

public class Pyramid implements Shape3D {

    private final double baseSide;
    private final double height;

    public Pyramid(double baseSide, double height) {
        if (baseSide <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    "Dimensions must be positive"
            );
        }

        this.baseSide = baseSide;
        this.height = height;
    }

    private double calculateSlantHeight() {
        return Math.sqrt(
                Math.pow(height, 2) +
                        Math.pow(baseSide / 2, 2)
        );
    }

    @Override
    public double calculateVolume() {
        return Math.pow(baseSide, 2) * height / 3;
    }

    @Override
    public double calculateSurfaceArea() {
        double baseArea = Math.pow(baseSide, 2);
        double lateralArea = 2 * baseSide * calculateSlantHeight();

        return baseArea + lateralArea;
    }
}

