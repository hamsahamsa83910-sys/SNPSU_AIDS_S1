//package com.snpsu.Datastructure.LinkedList;
//
//class Node {
//    int data;
//    Node prev;
//    Node next;
//
//    Node(int data) {
//        this.data = data;
//        this.prev = null;
//        this.next = null;
//    }
//}
//
//public class DLL {
//
//    Node head;
//
//    DLL() {
//        this.head = null;
//    }
//
//    // Insert at Head
//    void insertAtHead(int val) {
//        Node n = new Node(val);
//
//        n.next = head;
//
//        if (head != null) {
//            head.prev = n;
//        }
//
//        head = n;
//    }
//
//    // Insert at Tail
//    void insertAtTail(int val) {
//        Node n = new Node(val);
//
//        if (head == null) {
//            head = n;
//            return;
//        }
//
//        Node temp = head;
//
//        while (temp.next != null) {
//            temp = temp.next;
//        }
//
//        temp.next = n;
//        n.prev = temp;
//    }
//
//    // Get Linked List Size
//    int getLLSize() {
//        int size = 0;
//
//        Node temp = head;
//
//        while (temp != null) {
//            size++;
//            temp = temp.next;
//        }
//
//        return size;
//    }
//
//    // Insert at Position
//    void insertAtPos(int val, int pos) {
//
//        int size = getLLSize();
//
//        if (pos < 0 || pos > size) {
//            System.out.println("Invalid Position");
//            return;
//        }
//
//        Node n = new Node(val);
//
//        // Insert at Head
//        if (pos == 0) {
//
//            n.next = head;
//
//            if (head != null) {
//                head.prev = n;
//            }
//
//            head = n;
//            return;
//        }
//
//        Node temp = head;
//
//        while (--pos > 0) {
//            temp = temp.next;
//        }
//
//        n.next = temp.next;
//        n.prev = temp;
//
//        if (temp.next != null) {
//            temp.next.prev = n;
//        }
//
//        temp.next = n;
//    }
//
//    // Print Forward
//    void printDLL() {
//
//        Node temp = head;
//
//        while (temp != null) {
//            System.out.print(temp.data + " <-> ");
//            temp = temp.next;
//        }
//
//        System.out.println("null");
//    }
//
//    // Print Reverse
//    void printReverse() {
//
//        if (head == null) {
//            System.out.println("null");
//            return;
//        }
//
//        Node temp = head;
//
//        while (temp.next != null) {
//            temp = temp.next;
//        }
//
//        while (temp != null) {
//            System.out.print(temp.data + " <-> ");
//            temp = temp.prev;
//        }
//
//        System.out.println("null");
//    }
//}
//
//
//class Driver {
//
//    public static void main(String[] args) {
//
//        DLL dll = new DLL();
//
//        dll.insertAtTail(45);
//        dll.insertAtHead(10);
//        dll.insertAtHead(20);
//        dll.insertAtHead(30);
//
//        dll.printDLL();
//
//        dll.insertAtPos(500, 2);
//
//        dll.printDLL();
//
//        dll.printReverse();
//    }
//}