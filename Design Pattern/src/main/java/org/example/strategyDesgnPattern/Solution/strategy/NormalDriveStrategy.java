package org.example.strategyDesgnPattern.Solution.strategy;

public class NormalDriveStrategy implements DriveStrategyIntf {

    @Override
    public void drive() {
        System.out.println("Normal Drive");
    }
}
