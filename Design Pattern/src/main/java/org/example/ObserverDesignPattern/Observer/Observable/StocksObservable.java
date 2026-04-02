package org.example.ObserverDesignPattern.Observer.Observable;

import org.example.ObserverDesignPattern.Observer.Observer;

public interface StocksObservable {
    public void register(Observer observer);

    public void remove(Observer observer);

    public void notifySubscriber();

    public void setStockCount(int newStockAdded);

    public int getStockCount();
}
