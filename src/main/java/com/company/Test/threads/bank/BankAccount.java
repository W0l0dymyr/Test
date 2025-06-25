package com.company.Test.threads.bank;

class BankAccount {
    private int balance;

    public BankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    // Синхронізований метод для зняття грошей
    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " знімає: " + amount);
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " зняв. Новий баланс: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + " не може зняти: " + amount + ". Недостатньо коштів.");
        }
    }

    // Синхронізований метод для перевірки балансу
    public synchronized int getBalance() {
        return balance;
    }
}
