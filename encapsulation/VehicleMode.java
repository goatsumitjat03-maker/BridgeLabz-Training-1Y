abstract class VehicleMode {
    private int vehicleId;
    private String driverName;
    private double ratePerKm;

    public Vehicle(int vehicleId, String driverName, double ratePerKm) {
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        this.ratePerKm = ratePerKm;
    }

    public int getVehicleId() { return vehicleId; }
    public String getDriverName() { return driverName; }
    public double getRatePerKm() { return ratePerKm; }

    public abstract double calculateFare(double distance);

    public void getVehicleDetails() {
        System.out.println("ID: " + vehicleId + ", Driver: " + driverName + ", Rate: " + ratePerKm);
    }
}

interface GPS {
    String getCurrentLocation();
    void updateLocation(String location);
}

class Car extends Vehicle implements GPS {
    private String location;
    public Car(int id, String driver, double rate) { super(id, driver, rate); }
    public double calculateFare(double distance) { return getRatePerKm() * distance; }
    public String getCurrentLocation() { return location; }
    public void updateLocation(String location) { this.location = location; }
}

class Bike extends Vehicle implements GPS {
    private String location;
    public Bike(int id, String driver, double rate) { super(id, driver, rate); }
    public double calculateFare(double distance) { return getRatePerKm() * distance * 0.8; }
    public String getCurrentLocation() { return location; }
    public void updateLocation(String location) { this.location = location; }
}

class Auto extends Vehicle implements GPS {
    private String location;
    public Auto(int id, String driver, double rate) { super(id, driver, rate); }
    public double calculateFare(double distance) { return getRatePerKm() * distance * 0.9; }
    public String getCurrentLocation() { return location; }
    public void updateLocation(String location) { this.location = location; }
}

public class MainRide {
    public static void calculateFareForVehicle(Vehicle v, double distance) {
        System.out.println(v.getDriverName() + " Fare: " + v.calculateFare(distance));
    }

    public static void main(String[] args) {
        Vehicle v1 = new Car(101, "Ravi", 15);
        Vehicle v2 = new Bike(102, "Amit", 10);
        Vehicle v3 = new Auto(103, "Sumit", 12);
        calculateFareForVehicle(v1, 20);
        calculateFareForVehicle(v2, 20);
        calculateFareForVehicle(v3, 20);
    }
}