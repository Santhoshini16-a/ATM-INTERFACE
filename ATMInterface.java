import java.util.Scanner;

// --- 4. Create a class to represent the user's bank account ---
class BankAccount {
    private double balance;

    // Constructor to initialize the account with an initial balance
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // Method to check the balance (part of task 3)
    public double getBalance() {
        return balance;
    }

    // Method to deposit (part of task 3)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. Current balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount. Amount must be positive.");
        }
    }

    // Method to withdraw (part of task 3 & 6 - validation)
    public boolean withdraw(double amount) {
        // --- 6. Validate user input (sufficient balance) ---
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful. Current balance: $" + balance);
            return true;
        } else if (amount > balance) {
            // --- 7. Display appropriate messages ---
            System.out.println("Transaction failed: Insufficient balance.");
            return false;
        } else {
            // --- 7. Display appropriate messages ---
            System.out.println("Transaction failed: Withdrawal amount must be positive.");
            return false;
        }
    }
}

// --- 1. Create a class to represent the ATM machine ---
// --- 5. Connect the ATM class with the user's bank account class ---
class ATM {
    private BankAccount account;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    // --- 2. Design the user interface for the ATM ---
    public void displayMenu() {
        System.out.println("\n*** WELCOME TO THE ATM INTERFACE ***");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Exit");
        System.out.print("Please enter your choice: ");
    }

    public void start() {
        int choice;
        do {
            displayMenu();
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                processChoice(choice);
            } else {
                // Handle non-integer input
                System.out.println("Invalid input. Please enter a number from the menu.");
                scanner.next(); // Consume the invalid input
                choice = 0; // Keep the loop running
            }
        } while (choice != 4);
    }

    // --- 3. Implement methods for each option ---
    // --- 7. Display appropriate messages to the user ---
    private void processChoice(int choice) {
        switch (choice) {
            case 1:
                checkBalance();
                break;
            case 2:
                withdraw();
                break;
            case 3:
                deposit();
                break;
            case 4:
                System.out.println("Thank you for using the ATM. Goodbye!");
                scanner.close();
                break;
            default:
                System.out.println("Invalid choice. Please select a valid option (1-4).");
        }
    }

    private void checkBalance() {
        System.out.println("\nYour current balance is: $" + account.getBalance());
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: $");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            account.withdraw(amount); // The withdraw method handles validation and messages
        } else {
            System.out.println("Invalid amount entered. Please enter a number.");
            scanner.next(); // Consume invalid input
        }
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: $");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            account.deposit(amount); // The deposit method handles validation and messages
        } else {
            System.out.println("Invalid amount entered. Please enter a number.");
            scanner.next(); // Consume invalid input
        }
    }
}

// Main class to run the program
public class ATMInterfaceApp {
    public static void main(String[] args) {
        // Create a new bank account with an initial balance of $500.00
        BankAccount userAccount = new BankAccount(500.00);

        // Create an ATM instance and link it to the bank account
        ATM atmMachine = new ATM(userAccount);

        // Start the ATM interface
        atmMachine.start();
    }
}
