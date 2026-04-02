package org.example.ObserverDesignPattern.Observer;

import org.example.ObserverDesignPattern.Observer.Observable.StocksObservable;


public class User implements Observer {
    String email;
    StocksObservable observable;

    public User(String email, StocksObservable observable) {
        this.email = email;
        this.observable = observable;
    }


    @Override
    public void update() {
        sendEmail(email,"product is in stocks");

    }

    private void sendEmail(String email, String msg) {
        System.out.println("email sent to : "+email +"that there are "+observable.getStockCount());
    }
}
