class Vehicle {
    void move() {
        System.out.println("Vehicle moving");
    }
}

class Bike extends Vehicle {
    @Override
    void move() {
        System.out.println("Bike riding");
    }
}

public class Main11 {
    public static void main(String[] args) {
        Vehicle v = new Bike();
        v.move();
    }
}