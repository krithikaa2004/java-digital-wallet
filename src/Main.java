import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Wallet wallet = new Wallet();

        while (true) {

            System.out.println("\n===== DIGITAL WALLET =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Show All Accounts");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account ID: ");
                    String id = scanner.next();

                    System.out.print("Enter Name: ");
                    String name = scanner.next();

                    wallet.addAccount(new Account(id, name));
                    break;

                case 2:
                    System.out.print("Enter Account ID: ");
                    id = scanner.next();

                    System.out.print("Enter Amount: ");
                    double depositAmount = scanner.nextDouble();

                    wallet.deposit(id, depositAmount);
                    break;

                case 3:
                    System.out.print("Enter Account ID: ");
                    id = scanner.next();

                    System.out.print("Enter Amount: ");
                    double withdrawAmount = scanner.nextDouble();

                    wallet.withdraw(id, withdrawAmount);
                    break;

                case 4:
                    System.out.print("Enter Sender Account ID: ");
                    String sender = scanner.next();

                    System.out.print("Enter Receiver Account ID: ");
                    String receiver = scanner.next();

                    System.out.print("Enter Amount: ");
                    double transferAmount = scanner.nextDouble();

                    wallet.transfer(sender, receiver, transferAmount);
                    break;

                case 5:
                    System.out.print("Enter Account ID: ");
                    id = scanner.next();

                    wallet.showBalance(id);
                    break;

                case 6:
                    System.out.print("Enter Account ID: ");
                    id = scanner.next();

                    wallet.showTransactions(id);
                    break;

                case 7:
                    wallet.showAllAccounts();
                    break;

                case 8:
                    System.out.println("Thank you for using Digital Wallet!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}