package com.company.Test.tasks.reverseArray;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        int[] arr = {3,7,1,9,4};
reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static int[] reverse(int[] arr) {
        for(int i = 0; i< arr.length/2; i++){
            int temp = arr[i];
            arr[i]=arr[arr.length-1-i];
            arr[arr.length-1-i]=temp;
        }
        return arr;
    }
}
