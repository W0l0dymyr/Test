package com.company.Test.threads.bank;

public class Test {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(100);

        // Створюємо два потоки, які намагаються зняти гроші одночасно
        Thread user1 = new Thread(() -> account.withdraw(70), "Користувач 1");
        Thread user2 = new Thread(() -> account.withdraw(50), "Користувач 2");

        user1.start();
        user2.start();
    }
}
