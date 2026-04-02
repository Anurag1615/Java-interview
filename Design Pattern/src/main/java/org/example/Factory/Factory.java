package org.example.Factory;

import java.util.HashMap;
import java.util.function.Function;

public class Factory {

    private static final HashMap<ShapeType, Function<ShapeRequest, Shape>> register = new HashMap<>();

    static {
        register.put(ShapeType.CIRCLE, Circle::new);
        register.put(ShapeType.RECTANGLE, Rectangle::new);
        register.put(ShapeType.TRIANGLE, Triangle::new);
    }

    public static Shape getShape(ShapeType type, ShapeRequest request) {
        Function<ShapeRequest, Shape> creator = register.get(type);

        if (creator == null) {
            throw new IllegalArgumentException("Unknown shape type");
        }

        return creator.apply(request); // ✅ pass request
    }
}
