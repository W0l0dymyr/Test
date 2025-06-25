package com.company.Test.threads.executors;

import java.util.Random;
import java.util.concurrent.Callable;



public class Task implements Callable<Integer> {

    @Override
    public Integer call() throws Exception {
        Random random = new Random();
        int intRandom;
        try {
            intRandom=random.nextInt();
            Thread.sleep(700);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return intRandom;
    }
}
