package service;

import model.User;
import util.TransactionHistory;

import java.util.Scanner;

public class ATMService {

    private User user;
    private TransactionHistory history = new TransactionHistory();

    public ATMService(User user) {
        this.user = user;
    }

    public void menu(Scanner sc) {
        while (true) {
            System.out.println("\n1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> history.show();
                case 2 -> withdraw(sc);
                case 3 -> deposit(sc);
                case 4 -> transfer(sc);
                case 5 -> {
                    System.out.println("Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void withdraw(Scanner sc) {
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();

        if (amt > user.balance) {
            System.out.println("Insufficient balance");
        } else {
            user.balance -= amt;
            history.add("Withdraw: " + amt);
            System.out.println("Withdraw successful");
        }
    }

    private void deposit(Scanner sc) {
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();

        user.balance += amt;
        history.add("Deposit: " + amt);
        System.out.println("Deposit successful");
    }

    private void transfer(Scanner sc) {
        System.out.print("Enter recipient ID: ");
        String id = sc.next();

        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();

        if (amt > user.balance) {
            System.out.println("Insufficient balance");
        } else {
            user.balance -= amt;
            history.add("Transfer to " + id + ": " + amt);
            System.out.println("Transfer successful");
        }
    }
}