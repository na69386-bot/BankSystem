package bank.service;

import bank.model.Account;
import bank.model.Transaction;

public class BankService {

    public void deposit(Account acc, double amount) {
        if (acc == null) {
            System.out.println("Account nuk ekziston!");
            return;
        }
        try {
            acc.deposit(amount);
            System.out.println("Deposit u krye. Bilanci: " + acc.getBalance());
        } catch (Exception e) {
            System.out.println("Gabim: " + e.getMessage());
        }
    }

    public void withdraw(Account acc, double amount) {
        if (acc == null) {
            System.out.println("Account nuk ekziston!");
            return;
        }
        try {
            acc.withdraw(amount);
            System.out.println("Terheqja u krye. Bilanci: " + acc.getBalance());
        } catch (Exception e) {
            System.out.println("Gabim: " + e.getMessage());
        }
    }

    public void closeAccount(Account acc) {
        if (acc == null) {
            System.out.println("Account nuk ekziston!");
            return;
        }
        acc.closeAccount();
        System.out.println("Account u be CLOSED.");
    }

    public void transfer(Account from, Account to, double amount) {
        if (from == null || to == null) {
            System.out.println("Njera nga llogarite nuk ekziston!");
            return;
        }
        if (!from.isActive() || !to.isActive()) {
            System.out.println("Transfer nuk lejohet! Njera nga llogarite eshte CLOSED.");
            return;
        }

        try {
            from.withdraw(amount);
            to.deposit(amount);

            from.getTransactions().add(
                    new Transaction("TRANSFER", amount, "Dergoi te " + to.getAccountNumber())
            );
            to.getTransactions().add(
                    new Transaction("TRANSFER", amount, "Pranoi nga " + from.getAccountNumber())
            );

            System.out.println("Transferi u krye me sukses.");
            System.out.println("Bilanci dergues: " + from.getBalance());
            System.out.println("Bilanci pranues: " + to.getBalance());

        } catch (Exception e) {
            System.out.println("Gabim transferi: " + e.getMessage());
        }
    }
}
