package com.snpsu.threads.WayOfCreatingThreads;

class MyThread extends Thread{
    public void run(){
        for(int i =1; i<= 5; i++){
            System.out.println("child thread:" +i);
        }

    }
}
class Demo1 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
        for (int i = 1; i < 5; i++) {


            System.out.println("Main thread  ");
        }
    }
}