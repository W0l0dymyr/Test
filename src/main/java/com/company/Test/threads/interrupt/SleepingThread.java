package com.company.Test.threads.interrupt;

import java.lang.Thread;

public class SleepingThread implements Runnable {
    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " is getting sleep");
            Thread.sleep(5000);
            System.out.println(Thread.currentThread().getName() + " woke up");
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " is interrupted");
        }
        System.out.println(Thread.currentThread().getName()+ ": Закінчив виконання.");
    }
}
