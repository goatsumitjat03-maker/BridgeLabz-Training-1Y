class BankAccount implements Runnable {
    private String name;
    private String type;

    public BankAccount(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("User: " + name + " | Type: " + type + " | Priority: " + Thread.currentThread().getPriority() + " | Checking balance " + i);
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
            }
        }
    }
}

public class Example1 {
    public static void main(String[] args) {
        Thread premium = new Thread(new BankAccount("Amit", "Premium"));
        Thread regular = new Thread(new BankAccount("Rahul", "Regular"));
        Thread basic = new Thread(new BankAccount("Sohan", "Basic"));

        premium.setPriority(10);
        regular.setPriority(5);
        basic.setPriority(1);

        premium.start();
        regular.start();
        basic.start();
    }
}