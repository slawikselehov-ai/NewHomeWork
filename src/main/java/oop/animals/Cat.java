package oop.animals;

public class Cat extends Animal {

    private static int catCount = 0;
    private boolean satiety = false;

    public Cat(String name) {
        super(name);
        catCount++;
        this.satiety = false;
    }

    @Override
    public void run(int distance) {
        if (distance <= 200) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может столько бежать");
        }
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать");
    }

    public void eat(Plate plate) {
        if (plate.getFood() >= 10) {
            plate.decreaseFood(10);
            satiety = true;
            System.out.println(name + " поел");
        } else {
            System.out.println(name + " не стал есть (мало еды)");
        }
    }

    public boolean isSatiety() {
        return satiety;
    }

    public static int getCatCount() {
        return catCount;
    }
}