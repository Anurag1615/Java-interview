package org.example.strategyDesgnPattern.Solution;


import org.example.strategyDesgnPattern.Solution.strategy.SpecialDriveStrategy;

public class OffRoadVehicle extends Vehicle{
    OffRoadVehicle() {
        super(new SpecialDriveStrategy());
    }

    public static void main(String[] args) {
        new OffRoadVehicle().drive();
    }
}
