
import java.util.Scanner;

// Custom checked exception
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

// Account class
class Account {

    private double balance;

    static int userCount;

    // Static block
    static {
        userCount = 0;
        System.out.println("ATM System Initialized");
    }

    // Constructor
    Account(double balance) {
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be positive"
            );
        }

        balance = balance + amount;
        userCount++;

        System.out.println("Amount deposited successfully.");
    }

    // Withdrawal method
    void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be positive"
            );
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient Balance!"
            );
        }

        balance = balance - amount;
        userCount++;

        System.out.println("Withdrawal successful.");
    }

    // Balance inquiry
    void checkBalance() {
        userCount++;
        System.out.println("Current Balance = " + balance);
    }

    // Static method
    static void displayUserCount() {
        System.out.println("Total transactions = " + userCount);
    }
}

// Main class
public class ATM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account acc = new Account(5000);

        int choice;
        double amount;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter deposit amount: ");
                        amount = sc.nextDouble();

                        acc.deposit(amount);
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        amount = sc.nextDouble();

                        acc.withdraw(amount);
                        break;

                    case 3:
                        acc.checkBalance();
                        break;

                    case 4:
                        System.out.println("Thank you for using ATM.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InsufficientBalanceException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            }

        } while (choice != 4);

        Account.displayUserCount();

        sc.close();
    }
}
