package com.company.Test.threads.atm;

public class Client {
    private String name;
    private  int balance;

    public Client(String name, int balance) {
        this.name = name;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int sum) {
        this.balance=this.balance-sum;
    }
}
