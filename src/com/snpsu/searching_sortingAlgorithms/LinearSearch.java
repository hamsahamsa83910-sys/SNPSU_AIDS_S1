package com.snpsu.searching_sortingAlgorithms;

public class LinearSearch {
    static int linearSearch(int key, int[] arr){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {10,11,1,7,18,20};
        int key =18;
        int result =linearSearch(key,arr);
        if(result !=-1){
            System.out.println("Element was found at :" + result );

        }else{
            System.out.println("Element was not found");
        }


    }
}
// time complecity O(n)
