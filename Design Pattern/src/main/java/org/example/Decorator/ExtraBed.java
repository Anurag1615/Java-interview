package org.example.Decorator;

public class ExtraBed extends HotelRoomDecorator {
    ExtraBed(HotelRoom hotelRoom) {
        super(hotelRoom);
    }

    @Override
    public double cost() {
        return hotelRoom.cost() + 200;
    }

    @Override
    public String description() {
        return hotelRoom.description() + " + Extra bed";
    }

    @Override
    public String toString() {
        return description() + " | Cost: " + cost();
    }
}
