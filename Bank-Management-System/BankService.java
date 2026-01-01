import java.util.List;
import java.util.Collection;

public class BankService {
    private final BankManager bankManager;
    
    public BankService() {
        this.bankManager = new BankManager();
    }

    public String createAccount(String holderName, double initialBalance, AccountType accountType) {

        if (holderName == null || holderName.trim().isEmpty()) {
            return "Error: Account holder name cannot be empty";
        }
        
        if (initialBalance < 0) {
            return "Error: Initial balance cannot be negative";
        }
        
        if (accountType == null) {
            return "Error: Account type must be specified";
        }

        String accountNumber = generateAccountNumber();

        if (bankManager.createAccount(accountNumber, holderName.trim(), initialBalance, accountType)) {
            return "Success: Account created with number " + accountNumber;
        } else {
            return "Error: Failed to create account";
        }
    }

    public String deposit(String accountNumber, double amount) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return "Error: Account number cannot be empty";
        }
        
        if (amount <= 0) {
            return "Error: Deposit amount must be positive";
        }
        
        if (amount > 50000) {
            return "Error: Single deposit cannot exceed $50,000";
        }

        if (!bankManager.accountExists(accountNumber)) {
            return "Error: Account not found";
        }

        if (bankManager.deposit(accountNumber, amount)) {
            double newBalance = bankManager.getBalance(accountNumber);
            return String.format("Success: $%.2f deposited. New balance: $%.2f", amount, newBalance);
        } else {
            return "Error: Deposit failed";
        }
    }

    public String withdraw(String accountNumber, double amount) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return "Error: Account number cannot be empty";
        }
        
        if (amount <= 0) {
            return "Error: Withdrawal amount must be positive";
        }
        
        if (amount > 10000) {
            return "Error: Single withdrawal cannot exceed $10,000";
        }

        if (!bankManager.accountExists(accountNumber)) {
            return "Error: Account not found";
        }

        double currentBalance = bankManager.getBalance(accountNumber);
        if (currentBalance < amount) {
            return String.format("Error: Insufficient funds. Current balance: $%.2f", currentBalance);
        }

        if (bankManager.withdraw(accountNumber, amount)) {
            double newBalance = bankManager.getBalance(accountNumber);
            return String.format("Success: $%.2f withdrawn. New balance: $%.2f", amount, newBalance);
        } else {
            return "Error: Withdrawal failed";
        }
    }

    public String transfer(String fromAccount, String toAccount, double amount) {

        if (fromAccount == null || fromAccount.trim().isEmpty() || 
            toAccount == null || toAccount.trim().isEmpty()) {
            return "Error: Account numbers cannot be empty";
        }
        
        if (fromAccount.equals(toAccount)) {
            return "Error: Cannot transfer to the same account";
        }
        
        if (amount <= 0) {
            return "Error: Transfer amount must be positive";
        }
        
        if (amount > 25000) {
            return "Error: Single transfer cannot exceed $25,000";
        }

        if (!bankManager.accountExists(fromAccount)) {
            return "Error: Source account not found";
        }
        
        if (!bankManager.accountExists(toAccount)) {
            return "Error: Destination account not found";
        }

        double currentBalance = bankManager.getBalance(fromAccount);
        if (currentBalance < amount) {
            return String.format("Error: Insufficient funds. Current balance: $%.2f", currentBalance);
        }

        if (bankManager.transfer(fromAccount, toAccount, amount)) {
            double newBalance = bankManager.getBalance(fromAccount);
            return String.format("Success: $%.2f transferred from %s to %s. New balance: $%.2f", 
                               amount, fromAccount, toAccount, newBalance);
        } else {
            return "Error: Transfer failed";
        }
    }

    public String getBalance(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return "Error: Account number cannot be empty";
        }
        
        if (!bankManager.accountExists(accountNumber)) {
            return "Error: Account not found";
        }
        
        double balance = bankManager.getBalance(accountNumber);
        Account account = bankManager.getAccount(accountNumber);
        
        return String.format("Account: %s\nHolder: %s\nType: %s\nBalance: $%.2f", 
                           accountNumber, account.getHolderName(), 
                           account.getAccountType(), balance);
    }

    public String getTransactionHistory(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return "Error: Account number cannot be empty";
        }
        
        if (!bankManager.accountExists(accountNumber)) {
            return "Error: Account not found";
        }
        
        List<Transaction> history = bankManager.getTransactionHistory(accountNumber);
        
        if (history.isEmpty()) {
            return "No transactions found for account " + accountNumber;
        }
        
        StringBuilder result = new StringBuilder();
        result.append("Transaction History for Account: ").append(accountNumber).append("\n");
        result.append("=".repeat(50)).append("\n");
        
        for (Transaction transaction : history) {
            result.append(transaction.toString()).append("\n");
        }
        
        return result.toString();
    }

    public String getAllAccounts() {
        Collection<Account> accounts = bankManager.getAllAccounts();
        
        if (accounts.isEmpty()) {
            return "No accounts found in the system";
        }
        
        StringBuilder result = new StringBuilder();
        result.append("All Bank Accounts:\n");
        result.append("=".repeat(50)).append("\n");
        
        for (Account account : accounts) {
            result.append(account.toString()).append("\n");
        }
        
        return result.toString();
    }

    private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis() % 1000000;
    }
}