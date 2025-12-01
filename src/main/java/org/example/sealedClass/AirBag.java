package org.example.sealedClass;

public sealed interface AirBag permits Car {
    String safty();
}
