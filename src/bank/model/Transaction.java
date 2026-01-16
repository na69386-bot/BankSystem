package bank.model;

import java.time.LocalDateTime;

public class Transaction {

    private String type;
    private double amount;
    private String description;
    private LocalDateTime date;

    public Transaction(String type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.date = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "[" + date + "] " + type + ": " + amount + " | " + description;
    }
}
