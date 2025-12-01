package org.example.sealedClass;

public sealed class Car extends Vahicle implements AirBag permits ElectricCar   {
    @Override
    public String drive() {
        return "Car :";
    }

    @Override
    public String safty() {
        return "AirBag Working Car";
    }
}
