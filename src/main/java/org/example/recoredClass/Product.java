package org.example.recoredClass;

import java.math.BigDecimal;

public record Product(String name, BigDecimal cost, String brandName) {

    /*Validation before constructing product*/
    public Product {
        if (name != null && name.isEmpty()) {
            throw new IllegalArgumentException();
        }

        if (cost.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException();
        }
    }
}
