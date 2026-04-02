package org.example.strategyDesgnPattern.problem;

public class SportVehicle  extends Vehicle {
    @Override
    void derive() {
       System.out.println("Special Drive");
    }

    public static void main(String[] args) {
   new SportVehicle().derive();
    }
}
