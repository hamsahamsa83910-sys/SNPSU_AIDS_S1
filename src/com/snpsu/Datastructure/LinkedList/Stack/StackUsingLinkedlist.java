package com.snpsu.Datastructure.LinkedList.Stack;

public class StackUsingLinkedlist {

    Node top;

    // Node
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Push
    void push(int data) {
        Node newNode = new Node(data);

        newNode.next = top;
        top = newNode;
    }

    // Pop
    int pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return -1;
        }

        int value = top.data;
        top = top.next;

        return value;
    }

    // Peek
    int peek() {
        if (top == null) {
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data;
    }

    // Display
    void display() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }

        Node temp = top;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        StackUsingLinkedlist stack = new StackUsingLinkedlist();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack:");
        stack.display();

        System.out.println("Peek: " + stack.peek());

        System.out.println("Popped: " + stack.pop());
        System.out.println(("peek: "  + stack.peek()));
        System.out.println("popped:" + stack.pop());
        System.out.println("popped:" + stack.pop());
        System.out.println("peek:" + stack.peek());

        System.out.println("After pop:");
        stack.display();
    }
}