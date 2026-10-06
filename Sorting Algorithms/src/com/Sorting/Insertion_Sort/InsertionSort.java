package com.Sorting.Insertion_Sort;

import java.util.Arrays;

public class InsertionSort {
    static void main(String[] args) {
        int[] arr ={4,2,3,6,1,5};
        System.out.println(Arrays.toString(arr));
        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void insertionSort(int[] arr) {
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j > 0; j--) {
                if (arr[j]<arr[j-1]){
                    int temp = arr[j-1];
                    arr[j-1] = arr[j];
                    arr[j] = temp;
                }else{
                break;
            }
            }
        }
    }
}
