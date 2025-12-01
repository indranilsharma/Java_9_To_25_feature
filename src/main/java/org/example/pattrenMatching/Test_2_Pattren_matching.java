package org.example.pattrenMatching;

public class Test_2_Pattren_matching {

    public static String typeOfAnimal(Animal animal) {
        return switch (animal) {
            case Cat cat -> cat.name();
            case Tiger tiger -> tiger.name();
            case null -> "";
        };
    }


    public static String typeOfAnimalv2(Animal animal) {
        return switch (animal) {
            case Cat(var name, var color) -> name;
            case Tiger(var name, var color) -> name;
            case null -> "";
        };
    }

    /*GardedPattren*/
    public static String typeOfAnimalGardedPattren(Animal animal) {
        return switch (animal) {
            case Cat(var name, var color) when  name == null -> "";
            case Cat(var name, var color) -> name;
            case Tiger(var name, var color) when name == null -> "";
            case Tiger(var name, var color) -> name;
            case null -> "";
        };
    }

    public static void main(String[] args) {
        Animal cat = new Cat("Mini", "White");
        Tiger tiger = new Tiger("Bagha", "Yellow");
        System.out.println(typeOfAnimal(cat));
        System.out.println(typeOfAnimal(tiger));

        System.out.println(typeOfAnimalv2(new Cat("Mickey", "Brown")));
        System.out.println(typeOfAnimalv2(new Tiger("Shiva", "Black/Yellow")));

        System.out.println(typeOfAnimalGardedPattren(new Cat(null, "Brown")));
        System.out.println(typeOfAnimalGardedPattren(new Tiger("Shiva", "Black/Yellow")));
    }
}
