public class Account {

    private String accountId;
    private String name;
    private double balance;

    public Account(String accountId, String name) {
        this.accountId = accountId;
        this.name = name;
        this.balance = 0.0;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }

        balance += amount;
        System.out.println("₹" + amount + " deposited successfully.");
    }

   public boolean withdraw(double amount) {
    if (amount <= 0) {
        System.out.println("Amount must be greater than zero.");
        return false;
    }

    if (amount > balance) {
        System.out.println("Insufficient balance.");
        return false;
    }

    balance -= amount;
    System.out.println("₹" + amount + " withdrawn successfully.");
    return true;
}

    public double getBalance() {
        return balance;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getName() {
        return name;
    }
}