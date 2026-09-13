package org.example.Decorator;

public class ACRoom extends HotelRoomDecorator {

    ACRoom(HotelRoom room) {
        super(room);
    }

    @Override
    public double cost() {
        return hotelRoom.cost() + 1000;
    }

    @Override
    public String description() {
        return hotelRoom.description() + " + " + "AC";
    }

    @Override
    public String toString() {
        return description() + " | Cost: " + cost();
    }
}
