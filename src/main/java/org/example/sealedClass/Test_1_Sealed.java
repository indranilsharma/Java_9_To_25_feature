package org.example.sealedClass;

public class Test_1_Sealed {
    public static void main(String[] args) {
        var car = new Car();
        var bike = new Bike();
        System.out.println(car.getClass().getName());
        System.out.println(bike.getClass().getName());
        System.out.println(car.drive());
        System.out.println(bike.drive());
    }
}
