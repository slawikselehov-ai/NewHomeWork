package oop;

public class Park {

    public static class Attraction {

        String name;
        String workingHours;
        double price;

        public Attraction(String name, String workingHours, double price) {
            this.name = name;
            this.workingHours = workingHours;
            this.price = price;
        }

        public void printInfo() {
            System.out.println(
                    "Attraction: " + name +
                            " | Hours: " + workingHours +
                            " | Price: " + price
            );
        }
    }

    public static void main(String[] args) {

        Attraction rollerCoaster = new Attraction(
                "Roller Coaster", "10:00 - 22:00", 15.5
        );

        Attraction ferrisWheel = new Attraction(
                "Ferris Wheel", "09:00 - 21:00", 10.0
        );

        Attraction horrorHouse = new Attraction(
                "Horror House", "12:00 - 23:00", 20.0
        );

        rollerCoaster.printInfo();
        ferrisWheel.printInfo();
        horrorHouse.printInfo();
    }
}