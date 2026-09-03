package com.snpsu.Datastructure.LinkedList.Queues;

public class Queue {

    int[] arr;
    int front;
    int back;
    int size;

    Queue(int size) {
        this.size = size;
        arr = new int[size];

        front = -1;
        back = -1;
    }

    // INSERT
    void push(int val) {

        if (back == size - 1) {
            System.out.println("Overflow");
            return;
        }

        back++;
        arr[back] = val;

        if (front == -1) {
            front = 0;
        }
    }

    // DELETE
    void pop() {

        if (front == -1 || front > back) {
            System.out.println("Underflow");
            return;
        }

        System.out.println("Deleted: " + arr[front]);

        arr[front] = 0;
        front++;

        // Queue becomes empty
        if (front > back) {
            front = -1;
            back = -1;
        }
    }

    // VIEW FRONT ELEMENT
    int peek() {

        if (front == -1 || front > back) {
            System.out.println("Underflow");
            return -1;
        }

        return arr[front];
    }

    // CHECK EMPTY
    boolean isEmpty() {
        return front == -1 || front > back;
    }
}


class Driver1 {

    public static void main(String[] args) {

        Queue q = new Queue(5);

        q.push(5);
        q.push(9);
        q.push(6);
        q.push(4);
        q.push(2);

        System.out.println("Front element: " + q.peek());

        q.pop();
        q.pop();
        q.pop();
        q.pop();
        q.pop();

        System.out.println("Front element after pop: " + q.peek());
    }
}