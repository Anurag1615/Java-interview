package org.example.ChainOfResponsibility;

public class Manager extends Approver{
    @Override
    void approve(int noOfDays) {
        if(noOfDays<=3)
        {
            System.out.println("Approved by manager");
        }
        else
        {   if(next!=null)
          next.approve(noOfDays);
        }
    }
}
class Hr extends Approver{
    @Override
    void approve(int noOfDays) {
        if(noOfDays<10)
        {
            System.out.println("Leaved approved by hr "+ noOfDays);
        } else if (next!=null) {
            next.approve(noOfDays);
        }
    }
}

class Director extends Approver{
    @Override
    void approve(int noOfDays) {
        if(noOfDays<=30)
        {
            System.out.println("Leaved approved by Director "+ noOfDays);
        } else if (next!=null) {
            next.approve(noOfDays);
        }
    }
}
class CEO extends Approver{
    @Override
    void approve(int noOfDays) {
        if(noOfDays<=60)
        {
            System.out.println("Leaved approved by CEO "+ noOfDays);
        } else if (next!=null) {
            next.approve(noOfDays);
        }
    }
}
