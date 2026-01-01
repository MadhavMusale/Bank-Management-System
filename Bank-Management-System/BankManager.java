import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class BankManager {

    private final ConcurrentHashMap<String, Account> accounts;

    private final HashMap<String, ArrayList<Transaction>> transactionHistory;

    private final AtomicLong transactionCounter;

    public BankManager() {
        this.accounts = new ConcurrentHashMap<>();
        this.transactionHistory = new HashMap<>();
        this.transactionCounter = new AtomicLong(1000);
    }

    public boolean createAccount(String accountNumber, String holderName,
                                 double initialBalance, AccountType accountType) {

        if (accounts.containsKey(accountNumber)) {
            return false;
        }

        Account newAccount = new Account(accountNumber, holderName, initialBalance, accountType);
        accounts.put(accountNumber, newAccount);

        transactionHistory.put(accountNumber, new ArrayList<>());

        if (initialBalance > 0) {
            recordTransaction(accountNumber, TransactionType.DEPOSIT,
                    initialBalance, initialBalance, "Initial deposit");
        }

        return true;
    }

    public boolean deposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null || amount <= 0) {
            return false;
        }
        
        if (account.deposit(amount)) {
            recordTransaction(accountNumber, TransactionType.DEPOSIT, 
                            amount, account.getBalance(), "Cash deposit");
            return true;
        }
        return false;
    }

    public boolean withdraw(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null || amount <= 0) {
            return false;
        }
        
        if (account.withdraw(amount)) {
            recordTransaction(accountNumber, TransactionType.WITHDRAWAL, 
                            amount, account.getBalance(), "Cash withdrawal");
            return true;
        }
        return false;
    }

    public boolean transfer(String fromAccount, String toAccount, double amount) {
        Account from = accounts.get(fromAccount);
        Account to = accounts.get(toAccount);
        
        if (from == null || to == null || amount <= 0) {
            return false;
        }

        if (!from.hasSufficientFunds(amount)) {
            return false;
        }

        synchronized (this) {
            if (from.withdraw(amount) && to.deposit(amount)) {

                recordTransaction(fromAccount, TransactionType.TRANSFER_OUT, 
                                amount, from.getBalance(), "Transfer to " + toAccount);
                recordTransaction(toAccount, TransactionType.TRANSFER_IN, 
                                amount, to.getBalance(), "Transfer from " + fromAccount);
                return true;
            }
        }
        return false;
    }

    public double getBalance(String accountNumber) {
        Account account = accounts.get(accountNumber);
        return account != null ? account.getBalance() : -1;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public List<Transaction> getTransactionHistory(String accountNumber) {
        ArrayList<Transaction> history = transactionHistory.get(accountNumber);
        return history != null ? new ArrayList<>(history) : new ArrayList<>();
    }

    public Collection<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    public boolean accountExists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }

    private void recordTransaction(String accountNumber, TransactionType type, 
                                 double amount, double balanceAfter, String description) {
        String transactionId = "TXN" + transactionCounter.getAndIncrement();
        Transaction transaction = new Transaction(transactionId, accountNumber, 
                                                type, amount, balanceAfter, description);
        
        transactionHistory.get(accountNumber).add(transaction);
    }
}