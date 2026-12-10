package ru.geometry;

public class Rectangle implements Shape{
    private final double a;
    private final double b;

    public Rectangle(double a, double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public double calculateArea() {
        return a*b;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (a+b);
    }

    public double calculateDiagonal() {
        return Math.sqrt(a * a + b * b);
    }
}
