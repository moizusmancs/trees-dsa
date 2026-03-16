package com.moizusmancs.binaryTrees;


import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryTree{

    private Node root;
    private Scanner scanner = new Scanner(System.in);

    private class Node{
        int value;
        Node left;
        Node right;

        Node(int value){
            this.value = value;
        }
    }

    public void populate(){
        System.out.print("Enter root value: ");
        int value = scanner.nextInt();
        root = new Node(value);
        populate(root);
    }

    private void populate(Node node){
        System.out.print("Do you want to add left of " + node.value + "? (true/false): ");
        boolean left = scanner.nextBoolean();

        if (left) {
            System.out.print("Enter value of left child: ");
            int value = scanner.nextInt();
            node.left = new Node(value);
            populate(node.left);
        }

        System.out.print("Do you want to add right of " + node.value + "? (true/false): ");
        boolean right = scanner.nextBoolean();

        if (right) {
            System.out.print("Enter value of right child: ");
            int value = scanner.nextInt();
            node.right = new Node(value);
            populate(node.right);
        }
    }

    public void display() {
        display(root, "");
    }

    private void display(Node node, String indent) {

        if (node == null)
            return;

        System.out.println(indent + node.value);

        display(node.left, indent + "  ");
        display(node.right, indent + "  ");
    }

    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {

        if (node == null)
            return;

        inorder(node.left);
        System.out.print(node.value + " ");
        inorder(node.right);
    }

    public void preorder() {
        preorder(root);
        System.out.println();
    }

    private void preorder(Node node) {

        if (node == null)
            return;

        System.out.print(node.value + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public void postorder() {
        postorder(root);
        System.out.println();
    }

    private void postorder(Node node) {

        if (node == null)
            return;

        postorder(node.left);
        postorder(node.right);
        System.out.print(node.value + " ");
    }

    public void bfs(){
        bfs(root);
    }

    private void bfs(Node node){
        if (node == null){
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(node);

        while (!queue.isEmpty()){
            Node current = queue.poll();
            System.out.print(current.value + " ");

            if(current.left != null){
                queue.add(current.left);
            }

            if(current.right != null){
                queue.add(current.right);
            }
        }
        System.out.println();

    }


}