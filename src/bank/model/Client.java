package bank.model;

import java.util.ArrayList;
import java.util.List;

public class Client {

    private String clientId;
    private String firstName;
    private String lastName;
    private List<Account> accounts;

    public Client(String clientId, String firstName, String lastName) {
        this.clientId = clientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (ID: " + clientId + ")";
    }
}
