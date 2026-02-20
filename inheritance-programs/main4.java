class Vehicle {
    void move() {
        System.out.println("Vehicle moving");
    }
}

class Car extends Vehicle {
    void move() {
        System.out.println("Car driving");
    }
}

class ElectricCar extends Car {
    void move() {
        System.out.println("Electric car driving silently");
    }
}

public class Main4 {
    public static void main(String[] args) {
        Vehicle v = new ElectricCar();
        v.move();
    }
}