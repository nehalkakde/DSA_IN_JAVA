package com.Sorting.Bubble_Sort;

import java.util.Arrays;

public class BubbleSort {
    static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};//{4,2,3,6,1,5};
        System.out.println(Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void bubbleSort(int[] arr ){
        boolean swapped;
        for (int i = 0; i <arr.length ; i++) {
            swapped = false;
            for (int j = 1; j <= arr.length-i-1; j++) {
                if (arr[j-1]>arr[j]){
                   int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swapped = true;
                }
            }
            if (!swapped){// if swapping is not occur than swapped = false(!false)
                System.out.println("Already Sorted...");
                break;
            }
        }
    }
}
