class Activity implements Runnable {
    private String name;
    private int delay;

    public Activity(String name, int delay) {
        this.name = name;
        this.delay = delay;
    }

    public void run() {
        try {
            Thread.sleep(delay);
        } catch (Exception e) {}

        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " running | State: " + Thread.currentThread().getState());
            try { Thread.sleep(2000); } catch (Exception e) {}
        }
    }
}

public class Example4 {
    public static void main(String[] args) {
        Thread entry = new Thread(new Activity("Student Entry", 0));
        Thread question = new Thread(new Activity("Question Paper Distribution", 5000));
        Thread attendance = new Thread(new Activity("Attendance Marking", 10000));
        Thread collection = new Thread(new Activity("Answer Sheet Collection", 15000));

        question.setPriority(10);
        attendance.setPriority(8);
        entry.setPriority(5);
        collection.setPriority(7);

        entry.start();
        question.start();
        attendance.start();
        collection.start();
    }
}