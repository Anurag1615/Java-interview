package org.example.Decorator;

public abstract class HotelRoomDecorator implements HotelRoom {

    protected HotelRoom hotelRoom;

    HotelRoomDecorator(HotelRoom hotelRoom) {
        this.hotelRoom = hotelRoom;
    }

    @Override
    public double cost() {
        return hotelRoom.cost();
    }

    @Override
    public String description() {
        return hotelRoom.description();
    }
}
