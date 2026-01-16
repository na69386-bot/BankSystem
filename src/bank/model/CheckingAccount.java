package bank.model;

public class CheckingAccount extends Account {

    public CheckingAccount(String accountNumber, double balance) {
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
        if (amount > balance) {
            throw new IllegalArgumentException("Nuk ka fonde te mjaftueshme!");
        }

        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, "Checking withdraw"));
    }
}
