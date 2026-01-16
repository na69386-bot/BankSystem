package bank.main;

import bank.model.*;
import bank.service.Bank;
import bank.service.BankService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        BankService service = new BankService();

        int choice;

        do {
            System.out.println("""
                    
1. Hap Account
2. Deposit
3. Withdraw
4. Transfer
5. Shiko Bilancin & Statusin
6. Mbyll Account
7. Historik
0. Exit
""");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Nr Account: ");
                    String nr = sc.nextLine();

                    System.out.print("Bilanci fillestar: ");
                    double bal = sc.nextDouble();

                    System.out.print("1.Checking  2.Savings: ");
                    int type = sc.nextInt();
                    sc.nextLine();

                    Account acc = (type == 1)
                            ? new CheckingAccount(nr, bal)
                            : new SavingsAccount(nr, bal);

                    bank.addAccount(acc);
                    System.out.println("Account u krijua me sukses (ACTIVE).");
                }

                case 2 -> {
                    System.out.print("Nr Account: ");
                    Account acc = bank.findAccount(sc.nextLine());

                    System.out.print("Shuma: ");
                    service.deposit(acc, sc.nextDouble());
                }

                case 3 -> {
                    System.out.print("Nr Account: ");
                    Account acc = bank.findAccount(sc.nextLine());

                    System.out.print("Shuma: ");
                    service.withdraw(acc, sc.nextDouble());
                }

                case 4 -> {
                    System.out.print("Nga Account: ");
                    Account from = bank.findAccount(sc.nextLine());

                    System.out.print("Ne Account: ");
                    Account to = bank.findAccount(sc.nextLine());

                    System.out.print("Shuma: ");
                    double amount = sc.nextDouble();

                    service.transfer(from, to, amount);
                }

                case 5 -> {
                    System.out.print("Nr Account: ");
                    Account acc = bank.findAccount(sc.nextLine());

                    if (acc == null) {
                        System.out.println("Account nuk ekziston!");
                    } else {

                        System.out.println(
                                "Bilanci: " + acc.getBalance() +
                                        " | Statusi: " + acc.getStatus()
                        );
                    }
                }

                case 6 -> {
                    System.out.print("Nr Account: ");
                    service.closeAccount(bank.findAccount(sc.nextLine()));
                }

                case 7 -> {
                    System.out.print("Nr Account: ");
                    Account acc = bank.findAccount(sc.nextLine());

                    if (acc == null)
                        System.out.println("Account nuk ekziston!");
                    else
                        acc.getTransactions().forEach(System.out::println);
                }
            }

        } while (choice != 0);

        sc.close();
    }
}
