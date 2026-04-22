class Activity implements Runnable {
    String name;
    int delay;
    int priority;

    Activity(String name, int delay, int priority) {
        this.name = name;
        this.delay = delay;
        this.priority = priority;
    }

    public void run() {
        try {
            Thread.sleep(delay * 1000);
        } catch (InterruptedException e) {}
        System.out.println(Thread.currentThread().getName() + " - " + name + " started (Priority " + priority + ")");
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " cycle " + i + " state: " + Thread.currentThread().getState());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {}
        }
        System.out.println(name + " completed");
    }
}

public class ExamHall {
    public static void main(String[] args) {
        Thread entry = new Thread(new Activity("Student Entry Monitoring", 0, 5), "EntryThread");
        Thread paper = new Thread(new Activity("Question Paper Distribution", 5, 10), "PaperThread");
        Thread attendance = new Thread(new Activity("Attendance Marking", 10, 8), "AttendanceThread");
        Thread collection = new Thread(new Activity("Answer Sheet Collection", 15, 7), "CollectionThread");

        entry.setPriority(5);
        paper.setPriority(10);
        attendance.setPriority(8);
        collection.setPriority(7);

        entry.start();
        paper.start();
        attendance.start();
        collection.start();
    }
}
