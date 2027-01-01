package org.example.Adapter;

interface Distance {
    double getDistanceInKm();
}
class IndianDistance implements Distance {

    @Override
    public double getDistanceInKm() {
        return 100;
    }
}
class AmericanDis {

    public double getDistanceInMiles() {
        return 10;
    }
}
class AmericanDistance implements Distance
{
    @Override
    public double getDistanceInKm() {
        AmericanDis americanDis=new AmericanDis();
       return americanDis.getDistanceInMiles()* 1.60934;
    }
}

public class Main {

    public static void main(String[] args) {

        Distance distance = new AmericanDistance();


        System.out.println(distance.getDistanceInKm());
    }
}