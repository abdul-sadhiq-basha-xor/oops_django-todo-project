package oops;
class Vehicle {
    String brand;
    int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public void vehicle_info() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }
}

class Car extends Vehicle {
    int seats;

    public Car(String brand, int year, int seats) {
        super(brand, year);
        this.seats = seats;
    }

    @Override
    public void vehicle_info() {
        System.out.println("Brand: " + brand + ", Year: " + year + ", Seats: " + seats);
    }
}

class Bike extends Vehicle {
    String type;

    public Bike(String brand, int year, String type) {
        super(brand, year);
        this.type = type;
    }

    @Override
    public void vehicle_info() {
        System.out.println("Brand: " + brand + ", Year: " + year + ", Type: " + type);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 5);
        Bike bike = new Bike("Yamaha", 2023, "Sports");

        car.vehicle_info();
        bike.vehicle_info();
    }
}
