package org.example.ChainOfResponsibility;

public abstract class Approver {
    Approver next;

    void setNext(Approver next) {
        this.next = next;
    }

   abstract void approve(int noOfDays);
}
