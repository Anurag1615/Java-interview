package org.example.strategyDesgnPattern.Solution.strategy;

public class SpecialDriveStrategy implements DriveStrategyIntf {
    @Override
    public void drive() {
        System.out.println("Special Drive");
    }
}
