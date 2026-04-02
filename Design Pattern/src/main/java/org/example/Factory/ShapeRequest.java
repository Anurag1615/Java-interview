package org.example.Factory;

public class ShapeRequest {
    Double radius;
    Double width;
    Double height;
    String color;

    ShapeRequest(ShapeRequestBuilder shapeRequestBuilder) {
        this.height = shapeRequestBuilder.height;
        this.width = shapeRequestBuilder.width;
        this.color = shapeRequestBuilder.color;
        ;
        this.radius = shapeRequestBuilder.radius;
    }

    static class ShapeRequestBuilder {
        private Double radius;
        private Double width;
        private Double height;
        private String color;

        public ShapeRequestBuilder radius(Double radius) {
            this.radius = radius;
            return this;
        }

        public ShapeRequestBuilder width(Double width) {
            this.width = width;
            return this;
        }

        public ShapeRequestBuilder height(Double height) {
            this.height = height;
            return this;
        }

        public ShapeRequestBuilder color(String color) {
            this.color = color;
            return this;
        }

        public ShapeRequest build() {
            return new ShapeRequest(this);
        }
    }

     static ShapeRequestBuilder builder() {
        return new ShapeRequestBuilder();
    }
}