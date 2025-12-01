package org.example.pattrenMatching;

import java.util.Objects;

public class Test_1_Pattren_matching {
    public static String pattrenMatching(Object o) {
        if (o instanceof Integer) {
            var i = (Integer) o;
            return "Object is :" + i.getClass().getName() + " : " + i;
        }
        if (o instanceof String) {
            var s = (String) o;
            return "Object is :" + s.getClass().getName() + " : " + s;
        }
        return "Not a String or Integer";
    }


    public static String pattrenMatchingInstanceOf(Object o) {
        if (o instanceof Integer i) {
            return "Object is :" + i.getClass().getName() + " : " + i;
        }
        if (o instanceof String s) {
            return "Object is :" + s.getClass().getName() + " : " + s;
        }
        return "Not a String or Integer";
    }

    public static String pattrenMatchingSwitch(Object o) {
        return switch (o) {
            case Integer i -> "Object is :" + i.getClass().getName() + " : " + i;
            case String s -> "Object is :" + s.getClass().getName() + " : " + s;
            case null, default -> "Not a String or Integer";
        };
    }


    public static void main(String[] args) {

        System.out.println(pattrenMatching(10) + "\n" + pattrenMatching("Java21") + "\n" + pattrenMatching(null));
        System.out.println(pattrenMatchingInstanceOf(10) + "\n" + pattrenMatchingInstanceOf("Java21") + "\n" + pattrenMatchingInstanceOf(null));
        System.out.println(pattrenMatchingSwitch(10) + "\n" + pattrenMatchingSwitch("Java21") + "\n" + pattrenMatchingSwitch(null));
    }
}
