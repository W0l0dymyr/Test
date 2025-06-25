package com.company.Test.tasks.Fibo;

public class Test {
    public static void main(String[] args) {
        System.out.println(recursive(6));
    }

    private static long recursive(int n) {
        if(n<=1){
            return n;
        }
        return recursive(n-2)+recursive(n-1);
    }

}
