package com.moizusmancs;

import com.moizusmancs.binaryTrees.BinaryTree;
import com.moizusmancs.binaryTrees.MBT;

public class Main {
    static void main() {
        MBT tree = new MBT();

        tree.populateBinaryTree();


        System.out.print("\nInorder: ");
        tree.printInorder();

        System.out.print("Preorder: ");
        tree.printPreorder();

        System.out.print("Postorder: ");
        tree.printPostorder();

        System.out.print("BFS: ");
        tree.printBfs();
    }
}