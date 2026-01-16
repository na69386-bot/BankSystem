package bank.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Account implements Transactable {

    protected String accountNumber;
    protected double balance;
    protected AccountStatus status;
    protected List<Transaction> transactions;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.status = AccountStatus.ACTIVE;
        this.transactions = new ArrayList<>();
    }

    // Metoda abstracte withdraw → implementohet tek Checking/Savings
    public abstract void withdraw(double amount) throws Exception;

    // Deposit i implementuar per tr gjitha llogarite
    @Override
    public void deposit(double amount) {
        if (!isActive()) {
            throw new IllegalStateException("Account eshte i mbyllur (CLOSED)!");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Shuma duhet te jete pozitive!");
        }

        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, "Deposit"));
    }

    public void closeAccount() {
        status = AccountStatus.CLOSED;
    }

    public boolean isActive() {
        return status == AccountStatus.ACTIVE;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}
