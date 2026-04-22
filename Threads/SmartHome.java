import java.time.LocalTime;

class Device implements Runnable {
    String name;
    int interval;
    int priority;

    Device(String name, int interval, int priority) {
        this.name = name;
        this.interval = interval;
        this.priority = priority;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(LocalTime.now() + " - " + name + " cycle " + i + " (Priority " + priority + ")");
            try {
                Thread.sleep(interval * 1000);
            } catch (InterruptedException e) {}
        }
    }
}

public class SmartHome {
    public static void main(String[] args) {
        Thread security = new Thread(new Device("Security Camera", 3, 10));
        Thread temperature = new Thread(new Device("Temperature Sensor", 5, 7));
        Thread light = new Thread(new Device("Light Controller", 4, 5));
        Thread door = new Thread(new Device("Door Lock Monitor", 6, 5));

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
