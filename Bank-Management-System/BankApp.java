import java.util.Scanner;

public class BankApp {
    private final BankService bankService;
    private final Scanner scanner;
    
    public BankApp() {
        this.bankService = new BankService();
        this.scanner = new Scanner(System.in);
    }
    
    public static void main(String[] args) {
        BankApp app = new BankApp();
        app.run();
    }

    public void run() {
        System.out.println("=".repeat(50));
        System.out.println("    WELCOME TO JAVA BANK MANAGEMENT SYSTEM");
        System.out.println("=".repeat(50));
        
        while (true) {
            showMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    transfer();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    viewTransactionHistory();
                    break;
                case 7:
                    viewAllAccounts();
                    break;
                case 8:
                    System.out.println("\nThank you for using Java Bank Management System!");
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }

    private void showMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("           MAIN MENU");
        System.out.println("=".repeat(40));
        System.out.println("1. Create New Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Money");
        System.out.println("5. Check Balance");
        System.out.println("6. View Transaction History");
        System.out.println("7. View All Accounts (Admin)");
        System.out.println("8. Exit");
        System.out.println("=".repeat(40));
        System.out.print("Enter your choice (1-8): ");
    }

    private int getChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void createAccount() {
        System.out.println("\n--- CREATE NEW ACCOUNT ---");
        
        System.out.print("Enter account holder name: ");
        String holderName = scanner.nextLine();
        
        System.out.print("Enter initial deposit amount: $");
        double initialBalance;
        try {
            initialBalance = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format!");
            return;
        }
        
        System.out.println("Select account type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Checking Account");
        System.out.println("3. Business Account");
        System.out.print("Enter choice (1-3): ");
        
        AccountType accountType;
        try {
            int typeChoice = Integer.parseInt(scanner.nextLine());
            switch (typeChoice) {
                case 1:
                    accountType = AccountType.SAVINGS;
                    break;
                case 2:
                    accountType = AccountType.CHECKING;
                    break;
                case 3:
                    accountType = AccountType.BUSINESS;
                    break;
                default:
                    System.out.println("Invalid account type!");
                    return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid choice!");
            return;
        }
        
        String result = bankService.createAccount(holderName, initialBalance, accountType);
        System.out.println("\n" + result);
    }

    private void deposit() {
        System.out.println("\n--- DEPOSIT MONEY ---");
        
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        System.out.print("Enter deposit amount: $");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format!");
            return;
        }
        
        String result = bankService.deposit(accountNumber, amount);
        System.out.println("\n" + result);
    }

    private void withdraw() {
        System.out.println("\n--- WITHDRAW MONEY ---");
        
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        System.out.print("Enter withdrawal amount: $");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format!");
            return;
        }
        
        String result = bankService.withdraw(accountNumber, amount);
        System.out.println("\n" + result);
    }

    private void transfer() {
        System.out.println("\n--- TRANSFER MONEY ---");
        
        System.out.print("Enter source account number: ");
        String fromAccount = scanner.nextLine();
        
        System.out.print("Enter destination account number: ");
        String toAccount = scanner.nextLine();
        
        System.out.print("Enter transfer amount: $");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format!");
            return;
        }
        
        String result = bankService.transfer(fromAccount, toAccount, amount);
        System.out.println("\n" + result);
    }

    private void checkBalance() {
        System.out.println("\n--- CHECK BALANCE ---");
        
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        String result = bankService.getBalance(accountNumber);
        System.out.println("\n" + result);
    }

    private void viewTransactionHistory() {
        System.out.println("\n--- TRANSACTION HISTORY ---");
        
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        String result = bankService.getTransactionHistory(accountNumber);
        System.out.println("\n" + result);
    }

    private void viewAllAccounts() {
        System.out.println("\n--- ALL ACCOUNTS (ADMIN VIEW) ---");
        
        String result = bankService.getAllAccounts();
        System.out.println("\n" + result);
    }
}