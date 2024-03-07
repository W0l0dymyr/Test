package com.company.Test.threads.storeWaitNotify;

public class Store {
    private int product = -1;

    synchronized void produce(int product) {
        while (getProduct() >= 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(product + " is produced");
        setProduct(product);
        notify();
    }

    synchronized void consume() {
        while (getProduct() < 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(getProduct() + " is consumed");
        setProduct(-1);
        notify();
    }

    public int getProduct() {
        return product;
    }

    public void setProduct(int product) {
        this.product = product;
    }
}
