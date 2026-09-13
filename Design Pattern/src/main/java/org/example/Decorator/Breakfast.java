package org.example.Decorator;

public class Breakfast extends HotelRoomDecorator {
    Breakfast(HotelRoom hotelRoom) {
        super(hotelRoom);
    }

    @Override
    public double cost() {
        return hotelRoom.cost() + 100;
    }

    @Override
    public String description() {
        return hotelRoom.description() + " + Breakfast";
    }
    @Override
    public String toString() {
        return description() + " | Cost: " + cost();
    }
}
