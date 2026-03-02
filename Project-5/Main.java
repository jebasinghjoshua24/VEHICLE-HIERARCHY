
import java.util.Scanner;

abstract class Vehicle {
    String brand;
    int year;

    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    abstract void displayInfo();
}

class Car extends Vehicle {
    int numberOfDoors;

    Car(String brand, int year, int numberOfDoors) {
        super(brand, year);
        this.numberOfDoors = numberOfDoors;
    }

    void displayInfo() {
        System.out.println("Car Brand: " + brand + ", Year: " + year + ", Doors: " + numberOfDoors);
    }
}

class Bike extends Vehicle {
    boolean hasGear;

    Bike(String brand, int year, boolean hasGear) {
        super(brand, year);
        this.hasGear = hasGear;
    }

    void displayInfo() {
        System.out.println("Bike Brand: " + brand + ", Year: " + year + ", Has Gear: " + (hasGear ? "Yes" : "No"));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vehicles: ");
        int n = sc.nextInt();
        sc.nextLine();

        Vehicle[] vehicles = new Vehicle[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for vehicle " + (i + 1) + ":");
            System.out.print("Enter type (car/bike): ");
            String type = sc.nextLine();

            System.out.print("Enter brand: ");
            String brand = sc.nextLine();

            System.out.print("Enter year: ");
            int year = sc.nextInt();
            sc.nextLine();

            if (type.equalsIgnoreCase("car")) {
                System.out.print("Enter number of doors: ");
                int doors = sc.nextInt();
                sc.nextLine();
                vehicles[i] = new Car(brand, year, doors);
            } else if (type.equalsIgnoreCase("bike")) {
                System.out.print("Does the bike have gear? (yes/no): ");
                String gearInput = sc.nextLine();
                boolean hasGear = gearInput.equalsIgnoreCase("yes");
                vehicles[i] = new Bike(brand, year, hasGear);
            } else {
                System.out.println("Invalid type! Skipping this vehicle.");
                i--;
            }
            System.out.println();
        }

        System.out.println("Vehicle Information:");
        for (int i = 0; i < n; i++) {
            if (vehicles[i] != null) {
                vehicles[i].displayInfo();
            }
        }
    }
}