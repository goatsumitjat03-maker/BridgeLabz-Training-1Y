abstract class BankAccount {
    private int accountNumber;
    private String holderName;
    private double balance;

    public BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    public void deposit(double amount) { balance += amount; }
    public void withdraw(double amount) { if (balance >= amount) balance -= amount; }

    public abstract double calculateInterest();
}

interface Loanable {
    void applyForLoan(double amount);
    boolean calculateLoanEligibility();
}

class SavingsAccount extends BankAccount implements Loanable {
    public SavingsAccount(int number, String name, double balance) {
        super(number, name, balance);
    }
    public double calculateInterest() { return getBalance() * 0.04; }
    public void applyForLoan(double amount) { System.out.println("Savings Loan Applied: " + amount); }
    public boolean calculateLoanEligibility() { return getBalance() > 5000; }
}

class CurrentAccount extends BankAccount implements Loanable {
    public CurrentAccount(int number, String name, double balance) {
        super(number, name, balance);
    }
    public double calculateInterest() { return getBalance() * 0.02; }
    public void applyForLoan(double amount) { System.out.println("Current Loan Applied: " + amount); }
    public boolean calculateLoanEligibility() { return getBalance() > 10000; }
}

public class MainBank {
    public static void main(String[] args) {
        BankAccount a1 = new SavingsAccount(101, "Amit", 8000);
        BankAccount a2 = new CurrentAccount(102, "Sumit", 15000);
        System.out.println(a1.getHolderName() + " Interest: " + a1.calculateInterest());
        System.out.println(a2.getHolderName() + " Interest: " + a2.calculateInterest());
    }
}