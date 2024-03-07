package com.company.Test.threads.atm;

public class ATM {

    public void withdraw(Client client, int sum){

        client.setBalance(sum);
        System.out.println("Client "+client.getName()+" withdrew "+sum);
    }

    public void checkBalance(Client client){
        System.out.println(client.getName()+" has "+client.getBalance());
    }
}
