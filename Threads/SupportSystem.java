import java.util.Random;

class Ticket extends Thread {
    int number;
    String type;
    int priority;

    Ticket(int number, String type, int priority) {
        this.number = number;
        this.type = type;
        this.priority = priority;
    }

    public void run() {
        long start = System.currentTimeMillis();
        System.out.println("Ticket " + number + " (" + type + ", Priority " + priority + ") assigned to " + getName());
        System.out.println("Ticket " + number + " processing started");
        try {
            Thread.sleep(new Random().nextInt(5) * 1000 + 1000);
        } catch (InterruptedException e) {}
        System.out.println("Ticket " + number + " processing completed");
        long end = System.currentTimeMillis();
        System.out.println("Ticket " + number + " Total Time: " + (end - start) / 1000.0 + " seconds");
    }
}

public class SupportSystem {
    public static void main(String[] args) {
        Ticket[] tickets = new Ticket[10];
        tickets[0] = new Ticket(1, "Critical Bug", 10);
        tickets[1] = new Ticket(2, "Feature Request", 4);
        tickets[2] = new Ticket(3, "General Query", 2);
        tickets[3] = new Ticket(4, "Feedback", 1);
        tickets[4] = new Ticket(5, "Critical Bug", 10);
        tickets[5] = new Ticket(6, "Feature Request", 4);
        tickets[6] = new Ticket(7, "General Query", 2);
        tickets[7] = new Ticket(8, "Feedback", 1);
        tickets[8] = new Ticket(9, "Critical Bug", 10);
        tickets[9] = new Ticket(10, "Feature Request", 4);

        for (int i = 0; i < tickets.length; i++) {
            tickets[i].setName("Agent-" + (i + 1));
            tickets[i].setPriority(tickets[i].priority);
            tickets[i].start();
        }
    }
}
