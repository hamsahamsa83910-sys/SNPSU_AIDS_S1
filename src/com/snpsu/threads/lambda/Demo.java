package com.snpsu.threads.lambda;

public class Demo {
    public static void main(String[] args) {
//        Runnable task = new Runnable(){
//            public void run(){
//                System.out.println("Thread is running");
            Runnable task = ()->{
                System.out.println("Thread is running");
            };



    }
}
