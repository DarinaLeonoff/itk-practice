package ru.geometry;


import ru.geometrylib.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(3);
        System.out.println("S: " + circle.calculateArea());
        System.out.println("P: " + circle.calculatePerimeter());
        //после обновления библиотеки доступен расчет диаметра окружности
        System.out.println("D: " + circle.calculateDiameter());

        Rectangle rectangle = new Rectangle(10, 10);
        System.out.println("S: " + rectangle.calculateArea());
        System.out.println("P: " + rectangle.calculatePerimeter());
        System.out.println("Diagonal: " + rectangle.calculateDiagonal());

        Shape triangle = new Triangle(8, 5, 10);
        System.out.println("S: " + triangle.calculateArea());
        System.out.println("P: " + triangle.calculatePerimeter());

        //Проверка GeometryUtils
        Shape circle2 = new Circle(5);
        System.out.println("circle 1 is equals circle 2: " + ShapeComparator.haveEqualArea(circle, circle2));

        //проверка ThreeDimensionalShapes
        Shape3D cube = new Cube(5);
        Shape3D sphere = new Sphere(3);

        System.out.println("Cube volume: " + cube.calculateVolume());
        System.out.println("Sphere surface: " + sphere.calculateSurfaceArea());

        //Расширение библиотеки пирамидами
        Shape3D pyramid = new Pyramid(4, 3);

        System.out.println("Pyramid volume: " + pyramid.calculateVolume());
        System.out.println("Pyramid surface area: " + pyramid.calculateSurfaceArea());
    }
}