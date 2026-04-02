package org.example;

import org.example.ObserverDesignPattern.Observer.Observable.IphoneObservableImpl;
import org.example.ObserverDesignPattern.Observer.Observable.StocksObservable;
import org.example.ObserverDesignPattern.Observer.User;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        StocksObservable iphoneObservable=new IphoneObservableImpl();
        User user1 =new User("xyz@gmail.com",iphoneObservable);
        User user2=new User("abc@gmail.com",iphoneObservable);
        User user3=new User("lmn@gmail.com",iphoneObservable);
        User user4 =new User("ijk@gmail.com",iphoneObservable);

        iphoneObservable.register(user1);
        iphoneObservable.register(user2);
        iphoneObservable.register(user3);
        iphoneObservable.register(user4);
        iphoneObservable.setStockCount(10);
        iphoneObservable.setStockCount(10);
    }
}