interface Vehicle {
    void rent();
    void returnVehicle();
}

class Car implements Vehicle {
    public void rent() { System.out.println("Car Rented"); }
    public void returnVehicle() { System.out.println("Car Returned"); }
}

class Bike implements Vehicle {
    public void rent() { System.out.println("Bike Rented"); }
    public void returnVehicle() { System.out.println("Bike Returned"); }
}

class Bus implements Vehicle {
    public void rent() { System.out.println("Bus Rented"); }
    public void returnVehicle() { System.out.println("Bus Returned"); }
}