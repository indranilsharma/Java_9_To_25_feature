package org.example.sealedClass;

public sealed abstract class Vahicle permits Car, Bike {
    public abstract String drive();
}
