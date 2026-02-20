interface SmartDevice {
    void turnOn();
    void turnOff();
}

class Light implements SmartDevice {
    public void turnOn() { System.out.println("Light On"); }
    public void turnOff() { System.out.println("Light Off"); }
}

class AC implements SmartDevice {
    public void turnOn() { System.out.println("AC On"); }
    public void turnOff() { System.out.println("AC Off"); }
}

class TV implements SmartDevice {
    public void turnOn() { System.out.println("TV On"); }
    public void turnOff() { System.out.println("TV Off"); }
}