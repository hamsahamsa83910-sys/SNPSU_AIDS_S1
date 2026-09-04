package com.snpsu.DynamicProgramming.tabulation;

public class Tabulation {
    public static void main(String[] args) {
        int n = 100;
        // step 1
        int[] dp = new int[n];

        // step2
        dp[0] = 0;
        dp[1] = 1;

        //step 3
        for(int i= 2; i<n ;i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        // step 4
        System.out.println("Fibinocci:");
        for(int i= 0; i< n; i++){
            System.out.println(dp[i] + " ");
        }
        System.out.println();
    }
}
