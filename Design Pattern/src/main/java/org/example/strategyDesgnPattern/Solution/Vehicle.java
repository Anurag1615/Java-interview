package org.example.strategyDesgnPattern.Solution;


import org.example.strategyDesgnPattern.Solution.strategy.DriveStrategyIntf;

public class Vehicle {

    DriveStrategyIntf driveStrategyIntf;
    Vehicle(DriveStrategyIntf driveStrategyIntf)
    {
        this.driveStrategyIntf=driveStrategyIntf;
    }

    void drive()
    {
        driveStrategyIntf.drive();
    }
}
