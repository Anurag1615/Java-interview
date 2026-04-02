package org.example.strategyDesgnPattern.Solution;


import org.example.strategyDesgnPattern.Solution.strategy.NormalDriveStrategy;

public class NormalVehicle extends Vehicle{
    NormalVehicle() {
        super(new NormalDriveStrategy());
    }

    public static void main(String[] args) {
        new NormalVehicle().drive();
    }
}
