package oop;

import oop.shapes.*;

public class MainShapes {

    public static void main(String[] args) {

        Shape circle = new Circle(5, "Red", "Black");
        Shape rect = new Rectangle(4, 6, "Blue", "Green");
        Shape triangle = new Triangle(3, 4, 5, "Yellow", "Gray");

        circle.printInfo();
        rect.printInfo();
        triangle.printInfo();
    }
}