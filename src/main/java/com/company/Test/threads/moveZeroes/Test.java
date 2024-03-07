package com.company.Test.threads.moveZeroes;

public class Test {
    public static void main(String[] args) {
        int[] arr = {0,1,0,3,12};

        for (int i:fixedArr(arr)){
            System.out.println(i);
        }
    }

    static int[] fixedArr(int[] arr){
        int[] newArr= new int[arr.length];
        for(int i=0, j=0; i<= arr.length-1; i++){
            if(arr[i]==0){
                continue;
            }
            newArr[j]=arr[i];
            j++;
        }
        return newArr;
    }
}
