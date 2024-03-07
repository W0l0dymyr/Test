package com.company.Test.threads.restaurantSemaphore;

public class Test {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();
        Thread thread1 = new Thread(new Client( "Ivan", restaurant));
        Thread thread2 = new Thread(new Client( "Taras", restaurant));
        Thread thread3 = new Thread(new Client( "Bohdan", restaurant));
        Thread thread4 = new Thread(new Client( "Josyp", restaurant));
        Thread thread5 = new Thread(new Client( "Myroslav", restaurant));
        Thread thread6 = new Thread(new Client( "Petro", restaurant));
        Thread thread7 = new Thread(new Client( "Juchym", restaurant));
        Thread thread8 = new Thread(new Client( "Wiktor", restaurant));
        Thread thread9 = new Thread(new Client( "Symon", restaurant));
        Thread thread10 = new Thread(new Client( "Toma", restaurant));
        Thread thread11= new Thread(new Client( "Pylyp", restaurant));
        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();
        thread6.start();
        thread7.start();
        thread8.start();
        thread9.start();
        thread10.start();
        thread11.start();
    }
}
