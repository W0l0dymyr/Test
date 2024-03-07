package com.company.Test.threads.atm;

public class Withdrawing implements Runnable{
    private int sum;
    private Client client;
    private ATM atm;

    public Withdrawing(int sum, Client client, ATM atm) {
        this.sum = sum;
        this.client = client;
        this.atm = atm;
    }

    @Override
    public void run() {
        synchronized (getClient()){
            System.out.println(client.getName()+" wants to withdraw "+sum);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            getAtm().withdraw(getClient(), getSum());
        }
    }

    public Client getClient() {
        return client;
    }

    public ATM getAtm() {
        return atm;
    }

    public int getSum() {
        return sum;
    }
}
