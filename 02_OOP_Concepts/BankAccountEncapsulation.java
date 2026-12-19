public class BankAccountEncapsulation {
    private final String accountHolder;
    private double balance;

    public BankAccountEncapsulation(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = Math.max(0, initialBalance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid withdrawal amount.");
        }
        balance -= amount;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccountEncapsulation acc = new BankAccountEncapsulation("Rohit Singh", 1000.0);
        acc.deposit(500.0);
        acc.withdraw(250.0);
        System.out.println(acc.getAccountHolder() + " balance: " + acc.getBalance());
    }
}
