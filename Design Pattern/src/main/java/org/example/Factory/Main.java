package org.example.Factory;

public class Main {
    public static void main(String[] args) {


        Shape sh = Factory.getShape(ShapeType.CIRCLE, ShapeRequest.builder()
                .radius(5.0)
                .color("Red")
                .build());
        assert sh != null;
        sh.shape();


        sh = Factory.getShape(ShapeType.RECTANGLE, ShapeRequest.builder()
                .height(5.5)
                .width(6.7)
                .color("Black")
                .build());
        assert sh != null;
        sh.shape();
        sh = Factory.getShape(ShapeType.TRIANGLE, ShapeRequest.builder()
                .height(3.3)
                .width(5.0)
                .color("Green")
                .build());
        assert sh != null;
        sh.shape();
    }
}
