package com.snpsu.methods.recursion;

public class SumofN {
   static int sum(int n){
       //base cad\se
       if(n ==1){
           return 1;
       }else {
           return n + sum(n-1); // function call
       }

    }

    public static void main(String[] args) {
        int num =5;
        int result = sum(num);
        System.out.println(result);





    }
}
