package com.Sorting.Selection_Sort;

import java.util.Arrays;

public class SelectionSort {
    static void main(String[] args) {
        int[] arr ={4,2,3,6,1,5};
        System.out.println(Arrays.toString(arr));
        selectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void selectionSort(int[] arr){
        for (int i = 0; i < arr.length-1 ; i++) {
            int lastIndex = arr.length-i-1;
            int maxIndex = getMaxIndex(arr,0,lastIndex);
            swap(arr,maxIndex,lastIndex);

        }
    }
    static void swap(int[] arr,int first,int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
    static  int getMaxIndex(int[] arr, int start, int end){
        int max = start;
        for (int i = 0; i <= end ; i++) {
            if (arr[max] < arr[i]) {
                max = i;
            }
        }
        return max;
    }
}
