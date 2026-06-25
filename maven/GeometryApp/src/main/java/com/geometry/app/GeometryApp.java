package com.geometry.app;

import com.geometry.Circle;
import com.geometry.Rectangle;
import com.geometry.Shape2D;
import com.geometry.Triangle;
import com.geometry.threed.Cube;
import com.geometry.threed.Shape3D;
import com.geometry.threed.Sphere;
import com.geometry.utils.ShapeComparator;
import com.geometry.utils.UnitConverter;

public class GeometryApp {

    public static void main(String[] args) {
        System.out.println("=== 2D figures (geometry-core 1.1.0) ===");

        Shape2D circle = new Circle(5);
        Shape2D rectangle = new Rectangle(4, 6);
        Shape2D triangle = new Triangle(3, 4, 5);

        printShape2D(circle);
        printShape2D(rectangle);
        printShape2D(triangle);

        System.out.println();
        System.out.println("=== GeometryUtils (1.1.0-SNAPSHOT) ===");
        System.out.println("Площадь круга в м²: "
                + UnitConverter.squareCentimetersToSquareMeters(circle.getArea()));
        System.out.println(ShapeComparator.compareAreas(circle, rectangle));
        System.out.println("Большая фигура: "
                + ShapeComparator.getLargerByArea(circle, rectangle).getName());

        System.out.println();
        System.out.println("=== 3D figures (ThreeDimensionalShapes 1.1.0-SNAPSHOT) ===");

        Shape3D cube = new Cube(3);
        Shape3D sphere = new Sphere(2);

        printShape3D(cube);
        printShape3D(sphere);
    }

    private static void printShape2D(Shape2D shape) {
        System.out.printf("%s: area=%.2f, perimeter=%.2f%n",
                shape.getName(), shape.getArea(), shape.getPerimeter());
    }

    private static void printShape3D(Shape3D shape) {
        System.out.printf("%s: volume=%.2f, surfaceArea=%.2f%n",
                shape.getName(), shape.getVolume(), shape.getSurfaceArea());
    }
}
