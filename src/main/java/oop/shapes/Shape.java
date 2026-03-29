package oop.shapes;

public interface Shape {

    double area();
    double perimeter();

    String getFillColor();
    String getBorderColor();
    default void printInfo() {
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
        System.out.println("Fill color: " + getFillColor());
        System.out.println("Border color: " + getBorderColor());
        System.out.println("-------------------");
    }
}