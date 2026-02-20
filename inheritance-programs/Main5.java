class Account {
    final void deposit() {
        System.out.println("Deposit successful");
    }
}

class SavingsAccount extends Account {
}

public class Main5 {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount();
        s.deposit();
    }
}