package oop.animals;

public class Plate {

    private int food;

    public Plate(int food) {
        this.food = Math.max(food, 0);
    }

    public int getFood() {
        return food;
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
        }
    }

    public void decreaseFood(int amount) {
        if (amount > 0 && food - amount >= 0) {
            food -= amount;
        }
    }

    public void info() {
        System.out.println("Food in plate: " + food);
    }
}