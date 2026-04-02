package org.example.strategyDesgnPattern.Solution;


import org.example.strategyDesgnPattern.Solution.strategy.SpecialDriveStrategy;

public class SportVehicle extends Vehicle{
    SportVehicle() {
        super(new SpecialDriveStrategy());
    }

    public static void main(String[] args) {
        new SportVehicle().drive();
    }

}
