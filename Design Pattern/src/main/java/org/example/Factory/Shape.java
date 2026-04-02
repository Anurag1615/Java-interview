package org.example.Factory;

public interface Shape {
    void shape();
}

class Circle implements Shape {
    Double r;
    String color;

    public Circle(ShapeRequest shapeRequest) {
        r = shapeRequest.radius;
        color = shapeRequest.color;
    }

    @Override
    public void shape() {
        System.out.println("Circle  created with radios " + r + " and color " + color);
    }

}

class Rectangle implements Shape {
    Double height;
    Double width;
    String color;

    public Rectangle(ShapeRequest shapeRequest) {
        this.height = shapeRequest.height;
        this.width = shapeRequest.width;
        this.color = shapeRequest.color;
        ;
    }

    @Override
    public void shape() {
        System.out.println("Rectangle created with height " + height + " width " + width +"color "+color);
    }
}

class Triangle implements Shape {

    Double height;
    Double width;
    String color;

    public Triangle(ShapeRequest shapeRequest) {
        this.height = shapeRequest.height;
        this.width = shapeRequest.width;
        this.color = shapeRequest.color;
        ;
    }

    @Override
    public void shape() {
        System.out.println("Triangle  created with height " + height + " width " + width +" color "+color);
    }
}


