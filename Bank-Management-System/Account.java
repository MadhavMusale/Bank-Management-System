import java.time.LocalDateTime;

public class Account {
    private String accountNumber;
    private String holderName;
    private double balance;
    private AccountType accountType;
    private LocalDateTime createdDate;
    
    // Constructor
    public Account(String accountNumber, String holderName, double initialBalance, AccountType accountType) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;
        this.accountType = accountType;
        this.createdDate = LocalDateTime.now();
    }
    

    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getHolderName() {
        return holderName;
    }
    
    public synchronized double getBalance() {
        return balance;
    }
    
    public AccountType getAccountType() {
        return accountType;
    }
    
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    

    public synchronized boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }
    
    public synchronized boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public synchronized boolean hasSufficientFunds(double amount) {
        return balance >= amount;
    }
    
    @Override
    public String toString() {
        return String.format("Account[%s] - %s (%s) - Balance: $%.2f", 
                           accountNumber, holderName, accountType, balance);
    }
}