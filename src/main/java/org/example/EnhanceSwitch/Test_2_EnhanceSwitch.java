package org.example.EnhanceSwitch;

public class Test_2_EnhanceSwitch {
    enum Country {INDIA, USA, GERMANY}

    public static double taxCalculate(Country contry, double income, int age) {
        return switch (contry) {
            case USA -> {
                yield income < 40000 ? 0.10 : (income < 100000) ? 0.20 : 0.18;
            }
            case INDIA -> {
                if (age < 60) {
                    yield income < 500000 ? 0.05 : 0.20;
                } else {
                    yield income < 1200000 ? 0.07 : 0.25;
                }
            }
            case GERMANY -> {
                double baseRate = income < 700000 ? 0.4 : 0.45;
                yield age > 65 ? baseRate - 0.02 : baseRate;
            }
            /* By-default unreachable */
            default -> {
                System.out.println("Your " + contry + " is not listed ");
                yield 0.05;
            }
        };
    }

    public static void main(String[] args) {
        var taxCalculate = taxCalculate(Country.INDIA, 1700000, 55);
        System.out.println(taxCalculate);
    }
}
