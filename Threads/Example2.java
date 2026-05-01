class Device implements Runnable {
    private String name;
    private int interval;

    public Device(String name, int interval) {
        this.name = name;
        this.interval = interval;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(name + " running | Time: " + System.currentTimeMillis());
            try {
                Thread.sleep(interval * 1000);
            } catch (Exception e) {
            }
        }
    }
}

public class Example2 {
    public static void main(String[] args) {
        Thread security = new Thread(new Device("Security Camera", 3));
        Thread temperature = new Thread(new Device("Temperature Sensor", 5));
        Thread light = new Thread(new Device("Light Controller", 4));
        Thread door = new Thread(new Device("Door Lock", 6));

        security.setPriority(10);
        temperature.setPriority(7);
        light.setPriority(5);
        door.setPriority(5);

        security.start();
        temperature.start();
        light.start();
        door.start();
    }
}