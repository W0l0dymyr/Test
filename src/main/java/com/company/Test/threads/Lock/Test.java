package com.company.Test.threads.Lock;

public class Test {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Thread thread1 = new Thread(counter::increment
                );
        Thread thread2 = new Thread(counter::increment);
        thread1.start();
        thread2.start();
        thread2.join();
        System.out.println(counter.getCount());
    }
}
