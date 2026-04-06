package com.codegnan.searching.sorting;

import java.util.Arrays;

public class LastDigitSort {

    public static void main(String[] args) {
        int[] arr = {89,29,17,36,25,11};
        BubbleSort(arr);
    }

    private static void BubbleSort(int[] arr) {

        for(int i = 0; i < arr.length - 1; i++) {
            boolean isSwapped = false;

            for(int j = 0; j < arr.length - 1 - i; j++) {

                int last1 = arr[j] % 10;
                int last2 = arr[j+1] % 10;

                if(last1 > last2 || (last1 == last2 && arr[j] > arr[j+1])) {

                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                    isSwapped = true;
                }
            }

            if(!isSwapped) break;
        }

        System.out.println(Arrays.toString(arr));
    }
}