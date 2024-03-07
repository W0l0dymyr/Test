package com.company.Test.threads.restaurantSemaphore;

//public class Restaurant {
//    private Queue<Client> queue;
//
//
//    public Restaurant() {
//        queue = new LinkedList<>();
//    }
//
//    public Queue<Client> getQueue() {
//        return queue;
//    }
//
//    public void setQueue(Queue<Client> queue) {
//        this.queue = queue;
//    }
//
//}

import java.util.concurrent.Semaphore;

public class Restaurant {
    private Semaphore semaphore;

    public Restaurant() {
        semaphore = new Semaphore(5);
    }

    public Semaphore getSemaphore() {
        return semaphore;
    }
}
