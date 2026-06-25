package com.geometry.utils;

import com.geometry.Shape2D;

public final class ShapeComparator {

    private ShapeComparator() {
    }

    public static Shape2D getLargerByArea(Shape2D first, Shape2D second) {
        return first.getArea() >= second.getArea() ? first : second;
    }

    public static String compareAreas(Shape2D first, Shape2D second) {
        int result = Double.compare(first.getArea(), second.getArea());
        if (result > 0) {
            return first.getName() + " больше по площади, чем " + second.getName();
        }
        if (result < 0) {
            return second.getName() + " больше по площади, чем " + first.getName();
        }
        return first.getName() + " и " + second.getName() + " имеют одинаковую площадь";
    }
}
