package com.Sorting.Cyclic_Sort;

import java.util.Arrays;

public class CyclicSort {
    static void main(String[] args) {
        int[] arr ={4,2,3,6,1,5};
        System.out.println(Arrays.toString(arr));
        cyclicSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static  void cyclicSort(int[] arr) {
        int i=0;
       while (i < arr.length-1){
           int correct = arr[i] - 1;
           if(arr[i]!=arr[correct]){
               int temp = arr[i];
               arr[i] = arr[correct];
               arr[correct] = temp;
            }else {
               i++;
           }
        }
    }
}
