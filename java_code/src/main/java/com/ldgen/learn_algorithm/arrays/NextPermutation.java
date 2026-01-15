package com.ldgen.learn_algorithm.arrays;

import java.util.Arrays;

/**
 * 下一个排列:
 * 输入一个长度为n的数组，将这个数组进行排序，并返回下一个排列。
 */
public class NextPermutation {
    public static void  nextPermutation(int[] arr){
        int k = arr.length - 2;
        System.out.println(k);
        while(k>0 && arr[k] >=arr[k+1]){
            k--;
        }
        if(k<0){
            Arrays.sort(arr);
            return;
        }
        int i = k+2;
        while(i<arr.length && arr[i] > arr[k]){
            i++;
        }
    }


    public static void main(String[] args) {
        int[] arr = {1,3,8,7,6,2};
        nextPermutation(arr);

    }
}
