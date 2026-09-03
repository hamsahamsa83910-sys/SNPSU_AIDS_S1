package com.snpsu.Datastructure.LinkedList.Trees.BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class BinaryTree {

    static Node createNode(int val) {
        return new Node(val);
    }

    // DFS - Postorder
    static void DFS(Node root) {

        if (root == null) {
            return;
        }

        DFS(root.left);
        DFS(root.right);

        System.out.print(root.data + " ");
    }

    // BFS - Level Order
    static void BFS(Node root) {

        if (root == null) {
            return;
        }

        Queue<Node> q = new LinkedList<>();

        q.offer(root);

        while (!q.isEmpty()) {

            Node front = q.poll();

            System.out.print(front.data + " ");

            if (front.left != null) {
                q.offer(front.left);
            }

            if (front.right != null) {
                q.offer(front.right);
            }
        }
    }

    // Height
    static int height(Node root) {

        if (root == null) {
            return 0;
        }

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    public static void main(String[] args) {

        // Level 1
        Node root = createNode(1);

        // Level 2
        root.left = createNode(2);
        root.right = createNode(3);

        // Level 3
        root.left.left = createNode(4);
        root.left.right = createNode(5);

        root.right.left = createNode(6);
        root.right.right = createNode(7);

        // Level 4
        root.left.right.left = createNode(8);

        root.right.left.left = createNode(15);
        root.right.left.right = createNode(9);

        System.out.print("BFS: ");
        BFS(root);

        System.out.println();

        System.out.print("DFS: ");
        DFS(root);

        System.out.println();

        System.out.println("Height: " + height(root));
    }
}