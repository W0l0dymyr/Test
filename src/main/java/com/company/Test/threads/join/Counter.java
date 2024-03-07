package com.company.Test.threads.join;

public class Counter {
    private int count;

    void increment(int num){
        for(int i =0;i<num;i++){
            count++;
        }
        System.out.println(count);
    }
}
