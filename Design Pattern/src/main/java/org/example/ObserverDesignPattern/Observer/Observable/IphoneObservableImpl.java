package org.example.ObserverDesignPattern.Observer.Observable;

import org.example.ObserverDesignPattern.Observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class IphoneObservableImpl implements StocksObservable {
    List<Observer> observerList = new ArrayList<>();
    int stockCount = 0;

    @Override
    public void register(Observer observer) {
        observerList.add(observer);
    }

    @Override
    public void remove(Observer observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifySubscriber() {
        for (Observer obj : observerList) {
            obj.update();
        }
    }

    @Override
    public void setStockCount(int newStockAdded) {
        if (stockCount == 0) {
            notifySubscriber();
        }
        stockCount = stockCount + newStockAdded;
    }

    @Override
    public int getStockCount() {
        return stockCount;
    }

}
