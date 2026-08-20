import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Wallet {

    private Map<String, Account> accounts;
    private Map<String, List<Transaction>> transactions;

    public Wallet() {
        accounts = new HashMap<>();
        transactions = new HashMap<>();
    }

    public void addAccount(Account account) {

        if (accounts.containsKey(account.getAccountId())) {
            System.out.println("Account already exists.");
            return;
        }

        accounts.put(account.getAccountId(), account);
        transactions.put(account.getAccountId(), new ArrayList<>());

        System.out.println("Account created successfully.");
    }

    public Account findAccount(String accountId) {
        return accounts.get(accountId);
    }

    public void deposit(String accountId, double amount) {

        Account account = findAccount(accountId);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        account.deposit(amount);

        transactions.get(accountId).add(
                new Transaction("DEPOSIT", amount, "Money added")
        );
    }

    public void withdraw(String accountId, double amount) {

        Account account = findAccount(accountId);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        boolean successful = account.withdraw(amount);

        if (successful) {
            transactions.get(accountId).add(
                    new Transaction("WITHDRAW", amount, "Money withdrawn")
            );
        }
    }

    public void transfer(String fromId, String toId, double amount) {

        Account sender = findAccount(fromId);
        Account receiver = findAccount(toId);

        if (sender == null || receiver == null) {
            System.out.println("One or both accounts not found.");
            return;
        }

        boolean successful = sender.withdraw(amount);

        if (successful) {

            receiver.deposit(amount);

            transactions.get(fromId).add(
                    new Transaction("TRANSFER", amount, "Sent to " + toId)
            );

            transactions.get(toId).add(
                    new Transaction("TRANSFER", amount, "Received from " + fromId)
            );

            System.out.println("Transfer successful.");
        }
    }

    public void showBalance(String accountId) {

        Account account = findAccount(accountId);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.println(
                account.getName() + "'s balance: ₹" + account.getBalance()
        );
    }

    public void showTransactions(String accountId) {

        if (!transactions.containsKey(accountId)) {
            System.out.println("Account not found.");
            return;
        }

        System.out.println("\nTransaction History:");

        List<Transaction> history = transactions.get(accountId);

        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (Transaction transaction : history) {
            System.out.println(transaction);
        }
    }

    public void showAllAccounts() {

        System.out.println("\nAll Accounts:");

        for (Account account : accounts.values()) {
            System.out.println(
                    account.getAccountId()
                    + " - "
                    + account.getName()
                    + " - ₹"
                    + account.getBalance()
            );
        }
    }
}