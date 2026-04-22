class BankAccount implements Runnable {
    String name;
    int priority;
    String type;

    BankAccount(String name, String type, int priority) {
        this.name = name;
        this.type = type;
        this.priority = priority;
    }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " (" + type + ", Priority " + priority + ") checking balance " + i);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {}
        }
    }
}

public class BankSimulation {
    public static void main(String[] args) {
        Thread premium = new Thread(new BankAccount("Alice", "Premium", 10));
        Thread regular = new Thread(new BankAccount("Bob", "Regular", 5));
        Thread basic = new Thread(new BankAccount("Charlie", "Basic", 1));

        premium.setPriority(10);
        regular.setPriority(5);
        basic.setPriority(1);

        premium.start();
        regular.start();
        basic.start();
    }
}
