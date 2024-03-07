package com.company.Test.threads.join;

public class Test {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Thread thread1 = new Thread(()-> counter.increment(12000));
        Thread thread2 = new Thread(()-> counter.increment(2000));

        thread1.start();
        thread1.join();
        thread2.start();


    }


}
