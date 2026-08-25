package com.snpsu.arrays;

public class FinMax {
    public static void main(String[] args) {
        int [] arr = {2,7,35,98,78};
        int max = arr[0];
        for(int i =1; i<arr.length;i++){
            if(arr[i]> max){
                max =arr[i];
            }
        }
        System.out.println("MAx is :" + max);
    }
}
