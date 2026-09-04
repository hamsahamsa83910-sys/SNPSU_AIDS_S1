package com.snpsu.DynamicProgramming.Memorization;

import java.util.Arrays;

public class Fibonacci {
    static int fib(int n , int[] dp){
        if(n == 0 || n==1){
            return n;
        }else{
            // step 3  - checks if and exists or not!
            if(dp[n] != -1){
                return dp[n];
            }
            // step 2 - dont return first store
            dp[n]=fib(n-1 , dp)  + fib(n-2 , dp);
            return dp[n];
        }
    }

    public static void main(String[] args) {
        int n =100;
        // step 1 - create dp array
        int[] dp = new int[n];
        Arrays.fill(dp , -1);

        for(int i =0; i<n ; i++){
            System.out.println(fib(i , dp) + " ");
        }
    }
}
