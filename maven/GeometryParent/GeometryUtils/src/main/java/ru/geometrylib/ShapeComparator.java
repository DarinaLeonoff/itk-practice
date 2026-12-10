package ru.geometrylib;

import ru.geometry.Shape;

public class ShapeComparator {
    public static boolean haveEqualArea(Shape shape1, Shape shape2) {
        return Double.compare(
                shape1.calculateArea(),
                shape2.calculateArea()
        ) == 0;
    }
}
