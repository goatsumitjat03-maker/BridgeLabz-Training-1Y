interface Vehicle {
    void displaySpeed();
    default void displayBattery() {
        System.out.println("Battery: 80%");
    }
}

class Car implements Vehicle {
    public void displaySpeed() { System.out.println("Speed: 120 km/h"); }
}

class ElectricCar implements Vehicle {
    public void displaySpeed() { System.out.println("Speed: 90 km/h"); }
    public void displayBattery() { System.out.println("Battery: 70%"); }
}

class VehicleTest {
    public static void main(String[] args) {
        Vehicle car = new Car();
        car.displaySpeed();
        car.displayBattery();

        Vehicle eCar = new ElectricCar();
        eCar.displaySpeed();
        eCar.displayBattery();
    }
}