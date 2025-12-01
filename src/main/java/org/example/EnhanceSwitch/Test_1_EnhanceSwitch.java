package org.example.EnhanceSwitch;

import java.time.Month;
import java.time.Year;

public class Test_1_EnhanceSwitch {

    /*old way*/
    public static int getDays(Month month, int year) {
        int noOfDays = 0;
        switch (month) {
            case APRIL:
            case JUNE:
            case SEPTEMBER:
            case NOVEMBER:
                noOfDays = 30;
                break;
            case FEBRUARY:
                noOfDays = Year.isLeap(year) ? 29 : 28;
                break;
            default:
                noOfDays = 31;
        }
        return noOfDays;
    }

    public static int getDaysMordanWay(Month month, int year) {
        return switch (month) {
            case APRIL, JUNE, SEPTEMBER, NOVEMBER -> 30;
            case FEBRUARY -> {
                System.out.println("I am inside FEBRUARY" + year);
                yield Year.isLeap(year) ? 29 : 28;
            }
            default -> 31;
        };
    }

    public static void main(String[] args) {
        System.out.println(getDays(Month.AUGUST, 2020));
        System.out.println(getDays(Month.FEBRUARY, 2024));
        System.out.println(getDaysMordanWay(Month.OCTOBER, 2025));
        System.out.println(getDaysMordanWay(Month.FEBRUARY, 2024));
    }
}
