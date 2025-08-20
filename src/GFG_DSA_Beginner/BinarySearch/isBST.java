package GFG_DSA_Beginner.BinarySearch;

/*
Given the root of a binary tree. Check whether it is a BST or not.
Note: We are considering that BSTs can not contain duplicate Nodes.
A BST is defined as follows:

The left subtree of a node contains only nodes with keys less than the node's key.
The right subtree of a node contains only nodes with keys greater than the node's key.
Both the left and right subtrees must also be binary search trees.
 */

import java.net.BindException;

class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

public class isBST {
    public static void main(String[] args) {
        Node a = new Node(2);
        Node b = new Node(1);
        Node c = new Node(3);
        Node d = new Node(5);

        a.left = b;
        a.right = c;
        c.right = d;

        System.out.println(isBST(a));
    }

    static boolean BST(Node root, int min, int max) {
        Node left = root.left;
        boolean leftGood = true;
        Node right = root.right;
        boolean rightGood = true;

        if (left != null) {
            int max1 = Math.min(max, root.data);
            leftGood = left.data < max && left.data > min && BST(left, min, max1);
        }

        if (right != null) {
            min = Math.max(root.data, min);
            rightGood = right.data > min && right.data < max && BST(right, min, max);
        }

        return leftGood && rightGood;
    }

    static boolean isBST(Node root) {
        return BST(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
}
