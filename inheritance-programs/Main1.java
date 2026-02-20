class Engine {
    void start() {
        System.out.println("Engine starting");
    }
}

class Car {
    private Engine engine = new Engine();
    void drive() {
        engine.start();
        System.out.println("Car driving");
    }
}

public class Main1 {
    public static void main(String[] args) {
        Car car = new Car();
        car.drive();
    }
}