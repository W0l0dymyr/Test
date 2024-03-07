package com.company.Test.threads.atm;

public class CheckingBalance implements Runnable{
private Client client;
private ATM atm;

    public CheckingBalance(Client client, ATM atm) {
        this.client = client;
        this.atm = atm;
    }

    public CheckingBalance(Client client) {
        this.client = client;
    }

    @Override
    public void run() {
        synchronized (getClient()){
            System.out.println(client.getName()+" wants to know what is his balance");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            getAtm().checkBalance(getClient());
        }
    }

    public Client getClient() {
        return client;
    }

    public ATM getAtm() {
        return atm;
    }
}
