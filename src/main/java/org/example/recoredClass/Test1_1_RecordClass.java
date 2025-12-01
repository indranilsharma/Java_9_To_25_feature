package org.example.recoredClass;

import java.math.BigDecimal;

public class Test1_1_RecordClass {
    public static void main(String[] args) {
        Product product = new Product("Laptop", new BigDecimal("790000"), "HP");
        System.out.println(product);
        System.out.println(product.name());
       // Product product_Exp = new Product(null,new BigDecimal(0),"Zero");
        //System.out.println(product_Exp);
        Product product_1 = new Product("Laptop", new BigDecimal("790000"), "HP");
        System.out.println(product.hashCode());
        System.out.println(product_1.hashCode());
        System.out.println(product == product_1);
    }
}
