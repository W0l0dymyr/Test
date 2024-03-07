package com.company.Test.threads.storeWaitNotify;

public class Consumer implements Runnable{
    private Store store;

    public Consumer(Store store) {
        this.store = store;
    }



    @Override
    public void run() {
        for (int i = 0; i<10;i++){
            store.consume();
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


    }

    public Store getStore() {
        return store;
    }
}
