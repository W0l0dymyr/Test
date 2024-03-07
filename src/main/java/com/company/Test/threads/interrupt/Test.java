package com.company.Test.threads.interrupt;

public class Test {
    public static void main(String[] args) {
        Thread thread = new Thread(new SleepingThread());
        thread.start();

        try {
            Thread.sleep(200);
            thread.interrupt();
        }
        catch (InterruptedException e){
e.printStackTrace();
        }
    }
}
