package com.snpsu.Datastructure.LinkedList.Stack;

public class Stack {
    int [] arr;
    int top;
    int size;

    Stack(int size){
        this.size = size;
        top = -1;
        arr = new int[size];
    }

    void push(int val){
        if(top == size-1){
            System.out.println("stack overflow");
            return;
        }
        top ++;
        arr[top] = val;
    }

    void pop(){
        if(top == -1){
            System.out.println("stack underflow");
            return;
        }
        arr[top]=0; // clear the memory
        top--;
    }

    int Top(){
        if(top == -1){
            System.out.println("stack underflow!!!");
            return -1;
        }
        return arr[top];
    }

    boolean isEmpty(){
        return top == -1;
    }

}

class Driver{
    public static void main(String[] args) {
        Stack s = new Stack(10);
        s.push(3);
        s.push(8);
        s.push(4);
        s.push(5);
        s.push(7);
        s.push(9);
        System.out.println(s.Top());
        s.pop();
        s.pop();
        s.pop();
        s.pop();
        s.pop();
        s.pop();
        System.out.println(s.Top());


    }
}