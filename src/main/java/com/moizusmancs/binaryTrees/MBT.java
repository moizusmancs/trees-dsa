package com.moizusmancs.binaryTrees;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class MBT {

    private Node root;
    private Scanner scanner = new Scanner(System.in);

    public void populateBinaryTree(){
        System.out.print("Enter root value: ");
        int value = scanner.nextInt();
        root = new Node(value);
        populate(root);
    }

    private void populate(Node node){
        // Left child
        System.out.print("Enter value of left child of " + node.value + " (-1 for no child): ");
        int leftValue = scanner.nextInt();
        if (leftValue != -1) {
            node.left = new Node(leftValue);
            populate(node.left);
        }

        // Right child
        System.out.print("Enter value of right child of " + node.value + " (-1 for no child): ");
        int rightValue = scanner.nextInt();
        if (rightValue != -1) {
            node.right = new Node(rightValue);
            populate(node.right);
        }
    }

    public void printInorder(){
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node){
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.value);
        inorder(node.right);
    }

    public void printPreorder(){
        preorder(root);
        System.out.println();
    }

    private void preorder(Node node){
        if (node == null) return;
        System.out.print(node.value);
        preorder(node.left);
        preorder(node.right);
    }

    public void printPostorder(){
        postorder(root);
        System.out.println();
    }

    private void postorder(Node node){
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.value);
    }

    public void printBfs(){
        bfsi(root);
        System.out.println();
    }

    private void bfsi(Node node){
        if (node == null){
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(node);

        while (!q.isEmpty()){
            Node curr = q.poll();
            System.out.print(curr.value + " ");

            if(curr.left != null){
                q.add(curr.left);
            }
            if(curr.right != null){
                q.add(curr.right);
            }
        }
    }


    private class Node{
        int value;
        Node left;
        Node right;

        Node(int value){
            this.value = value;
        }
    }
}
