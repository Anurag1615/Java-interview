package org.example.ChainOfResponsibility;

public class Main {
    public static void main(String[] args) {

        Approver manager=new Manager();
        Approver hr=new Hr();
        Approver director=new Director();
        Approver ceo=new CEO();
        manager.setNext(hr);
        hr.setNext(director);
        director.setNext(ceo);
        manager.approve(90);

    }
}
