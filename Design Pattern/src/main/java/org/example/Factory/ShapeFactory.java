//package org.example.Factory;
//
//public interface ShapeFactory {
//   Shape create(ShapeRequest shapeRequest);
//}
////
//class CircleFactory implements ShapeFactory
//{
//    @Override
//    public Shape create(ShapeRequest shapeRequest) {
//        return new Circle(shapeRequest.radius,shapeRequest.color);
//    }
//}
//class RectangleFactory implements ShapeFactory
//{
//
//    @Override
//    public Shape create(ShapeRequest shapeRequest) {
//        return new Rectangle(shapeRequest.height,shapeRequest.width);
//    }
//}
//class TriAngleFactory implements ShapeFactory
//{
//
//    public TriAngleFactory(ShapeRequest shapeRequest) {
//    }
//
//    @Override
//    public Shape create(ShapeRequest shapeRequest) {
//        return new Triangle(shapeRequest.height,shapeRequest.width);
//    }
//}