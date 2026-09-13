package org.example.Decorator;

public class Client {
    public static void main(String[] args) {
        HotelRoom hotelRoom=new SimpleHotelRoom();
        System.out.println(hotelRoom);
        hotelRoom=new ACRoom(hotelRoom);
        System.out.println(hotelRoom);
        hotelRoom=new Breakfast(hotelRoom);
        System.out.println(hotelRoom);
        hotelRoom=new ExtraBed(hotelRoom);
        System.out.println(hotelRoom);

    }
}
