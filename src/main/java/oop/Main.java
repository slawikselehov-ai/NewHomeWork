package oop;

import oop.animals.*;

public class Main {

    public static void main(String[] args) {

        Cat[] cats = {
                new Cat("Barsik"),
                new Cat("Murzik"),
                new Cat("Tom")
        };

        Plate plate = new Plate(20);

        for (Cat cat : cats) {
            cat.eat(plate);
        }

        System.out.println("\nCat satiety:");
        for (Cat cat : cats) {
            System.out.println(cat.isSatiety());
        }

        plate.addFood(30);
        plate.info();

        System.out.println("\nCounts:");
        System.out.println("Cats: " + Cat.getCatCount());
        System.out.println("Dogs: " + Dog.getDogCount());
        System.out.println("Animals: " + Animal.getAnimalCount());
    }
}