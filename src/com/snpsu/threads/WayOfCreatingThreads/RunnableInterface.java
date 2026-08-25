package com.snpsu.threads.WayOfCreatingThreads;

class MyTask1 implements Runnable {
    public void run(){
        System.out.println("task1 is running");
    }

}
class MyTask2 implements Runnable{
    public void run(){
        System.out.println("task2 is running");
    }
}
class Demo{
    public static void main(String[] args) {
        MyTask1 task1 = new MyTask1();
        MyTask2 task2 = new MyTask2();
        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);
        t2.start();
        t1.start();
        System.out.println("Main thread is running");
    }
}


