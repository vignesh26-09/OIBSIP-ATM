package model;

public class User {
    public String userId;
    public String pin;
    public double balance;

    public User(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }
}