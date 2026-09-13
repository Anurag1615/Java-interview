package org.example.Decorator;


public class SimpleHotelRoom implements HotelRoom {
    @Override
    public double cost() {
        return 2000;
    }

    @Override
    public String description() {
        return "Simple hotel room";
    }

    @Override
    public String toString() {
        return description() + " | Cost: " + cost();
    }
}
