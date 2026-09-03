package com.snpsu.Datastructure.LinkedList;

class Node{
    int data;
    Node next; // pointing towords node obj
    Node (int data){
        this.data = data;
        this.next = null;
    }
}

public class SLL {

    Node head;
    SLL() {
        this.head = null;
    }

    void insertAtHead(int val){
        Node n = new Node(val); // create a node
        n.next = head;
        head = n;

    }

    void insertAtTail(int val){
        Node n = new Node(val);
        if(head == null) {
            head =n;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp= temp.next;
        }
        temp.next =n;
    }

    int getLLSize(){
        int size =0;
        Node temp = head;
        while(temp!=null){
            temp = temp.next;
            size++;
        }
        return size;
    }

    void insertAtPos(int val , int pos) {
        int size = getLLSize();
        Node n = new Node(val);
        if (pos < 0 || pos > size) {
            System.out.println("Get lost");
        } else if (pos == 0) {
            n.next = head;
            head = n;
        } else {
            Node temp = head;
            while (--pos > 0) {
                temp = temp.next;
            }
            n.next = temp.next;
            temp.next = n;
        }
    }
    void deleteAtHead(){
        if(head == null){
            System.out.println("linked list  is  empty nothing ");
            return;
        }
        Node toDelete = head;
        head = head.next;
        toDelete = null; // called as garbage collection

    }

    void deleteByValue(int val){
        if(head==null){
            System.out.println("linkedlist is empty");
            return;
        }
        if(head.data == val){
            deleteAtHead();
            return;
        }
        Node temp =  head;
        while(temp.next != null && temp.next.data!= val){ // until reaches target behind node
            temp = temp.next;
        }

        if(temp.next == null){
            System.out.println("value not found");
            return;
        }
        Node todelete = temp.next;
        temp.next = temp.next.next;
        todelete = null;

    }


    void printSLL(){
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " ->");
            temp = temp.next;

        }
        System.out.println("null");

    }
}

class Driver1{
    public static void main(String[] args) {
        SLL sll = new SLL();
        sll.insertAtTail(45);
        sll.insertAtHead(10);
        sll.insertAtHead(20);
        sll.insertAtHead(30);
        sll.insertAtHead(50);
        sll.printSLL();
        sll.insertAtPos(500, 1000);
        sll.printSLL();
        sll.deleteByValue(20);
        sll.printSLL();
        sll.deleteByValue(55);
        sll.printSLL();
        sll.deleteByValue(50);
        sll.printSLL();
    }
}