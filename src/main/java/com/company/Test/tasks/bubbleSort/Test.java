package com.company.Test.tasks.bubbleSort;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
int[]arr={34,1,76,3,12,5,6,11};
        System.out.println(Arrays.toString(sort(arr)));
    }



    public  static int[] sort(int[] array){
        for(int i=0; i< array.length; i++){
            for(int j=0; j<array.length-i-1; j++){
                if(array[j]>array[j+1]){
                    int temp = array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
            }
        }
        return array;
    }
}
