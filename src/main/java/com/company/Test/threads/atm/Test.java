package com.company.Test.threads.atm;

public class Test {
    public static void main(String[] args) {
        Client Peter = new Client("Peter", 10000);

        ATM atm = new ATM();


        Thread thread1 = new Thread(new CheckingBalance(Peter, atm));
        Thread thread2 = new Thread(new Withdrawing(3300,Peter, atm));
        Thread thread3 = new Thread(new CheckingBalance(Peter, atm));
        Thread thread4 = new Thread(new Withdrawing(2000,Peter, atm));
        Thread thread5 = new Thread(new CheckingBalance(Peter, atm));

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();

    }
}
