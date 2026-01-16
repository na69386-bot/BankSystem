package bank.model;

public interface Transactable {
    void deposit(double amount);
    void withdraw(double amount) throws Exception;
}
