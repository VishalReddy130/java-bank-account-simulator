import java.util.Scanner;

/**
 * Bank Account Simulator
 * Console app to deposit, withdraw, check balance, and view a transaction log.
 */
public class BankSimulator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bank Account Simulator ===");
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            name = "Account Holder";
        }

        System.out.print("Enter initial deposit: ");
        double initial = readDouble(scanner);
        Account account = new Account(name, Math.max(initial, 0));

        printMenu();

        boolean running = true;
        while (running) {
            System.out.print("\nChoose an option (1-5): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Amount to deposit: ");
                    double depositAmt = readDouble(scanner);
                    tryDeposit(account, depositAmt);
                    break;
                case "2":
                    System.out.print("Amount to withdraw: ");
                    double withdrawAmt = readDouble(scanner);
                    tryWithdraw(account, withdrawAmt);
                    break;
                case "3":
                    System.out.printf("Current balance: %.2f%n", account.getBalance());
                    break;
                case "4":
                    account.printStatement();
                    break;
                case "5":
                    System.out.println("Thank you for banking with us, " + account.getOwnerName() + "!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-5.");
                    printMenu();
            }
        }

        scanner.close();
    }

    private static void tryDeposit(Account account, double amount) {
        try {
            account.deposit(amount);
            System.out.println("Deposit successful.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void tryWithdraw(Account account, double amount) {
        try {
            account.withdraw(amount);
            System.out.println("Withdrawal successful.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static double readDouble(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, try again: ");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1) Deposit");
        System.out.println("2) Withdraw");
        System.out.println("3) Check balance");
        System.out.println("4) Print statement");
        System.out.println("5) Exit");
    }
}
