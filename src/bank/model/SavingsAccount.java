package bank.model;

public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 100;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) throws Exception {
        if (!isActive()) {
            throw new IllegalStateException("Account eshte i mbyllur!");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Shuma duhet te jete pozitive!");
        }
        if (balance - amount < MIN_BALANCE) {
            throw new IllegalArgumentException("Bilanci minimal i savings account: " + MIN_BALANCE);
        }

        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, "Savings withdraw"));
    }
}
