package org.example.var;

import java.util.List;
import java.util.Map;

public class Test_1_LVTI {
    public static void main(String[] args) {
        /* List.of() Immutable List collections */
        var list = List.of("India", "USA");
        System.out.println(list);

        /*Immutable Map */
        var map = Map.of("A", List.of("India", "USA"));
        System.out.println(map);

        var mapEntry = Map.ofEntries(Map.entry("A", List.of("India", "USA")));
        System.out.println(mapEntry);

        /*Old way */
        for (Map.Entry<String, List<String>> entry : mapEntry.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        mapEntry.forEach((var s, var string) -> {
            System.out.println("s = " + s);
        });


        /*Method*/
        var transform = transform("javanewfeature");
        System.out.println("transform :" + transform);
    }

    public static String transform(String s1) {
        return s1.toUpperCase();
    }
}
