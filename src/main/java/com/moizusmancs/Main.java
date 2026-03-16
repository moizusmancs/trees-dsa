package com.moizusmancs;

import com.moizusmancs.binaryTrees.BinaryTree;

public class Main {
    static void main() {
        BinaryTree tree = new BinaryTree();

        tree.populate();

        System.out.println("\nTree Structure:");
        tree.display();

        System.out.print("\nInorder: ");
        tree.inorder();

        System.out.print("Preorder: ");
        tree.preorder();

        System.out.print("Postorder: ");
        tree.postorder();

        System.out.print("BFS: ");
        tree.bfs();
    }
}