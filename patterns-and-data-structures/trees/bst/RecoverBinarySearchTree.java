package patterns.trees.bst;

public class RecoverBinarySearchTree {
    /*
     * Problem : Recover Binary Search Tree
     * LeetCode : #99
     * Link:
     * https://leetcode.com/problems/recover-binary-search-tree/
     * Pattern : BST Inorder Traversal (Track Previous Node)
     * Difficulty : Medium
     * Date Solved: 29-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used a range check (min, max) to find the problem node,
     * then could not find which node to swap it with.
     * The range check can also flag a node that was never
     * swapped.
     *
     * Optimal Approach:
     * Inorder traversal remembering the previous node.
     * - A break is where prev.val >= root.val.
     * - At the first break, first = prev (the bigger value).
     * - At every break, second = root (the smaller value).
     * - After the traversal, swap first.val and second.val.
     *
     * Why It Works:
     * Inorder of a correct BST is strictly increasing. One swap
     * causes two breaks, or only one if the two values are
     * neighbours in sorted order. Updating second at every
     * break covers both cases.
     *
     * Example: inorder 1 6 3 4 5 2 7
     *
     *   6 > 3  -> first = 6, second = 3
     *   5 > 2  -> second = 2
     *
     * Result: swap 6 and 2 -> 1 2 3 4 5 6 7
     *
     * Pattern Insight:
     * "BST with something out of order" is the trigger to look
     * at the inorder sequence.
     *
     * Mistake I Made:
     * - Passed prev as a parameter, so it held the parent
     * - Never updated prev
     * - Returned early and skipped the rest of the tree
     * - Declared the three nodes as local variables
     * - Swapped references instead of values
     *
     * Time Complexity: O(n) // each node visited once
     * Space Complexity: O(h) // recursion depth
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private static TreeNode prev = null;
    private static TreeNode first = null;
    private static TreeNode second = null;

    public static void recoverTree(TreeNode root) {
        if (root == null)
            return;

        prev = null;
        first = null;
        second = null;

        inorder(root);

        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }

    private static void inorder(TreeNode root) {
        if (root == null)
            return;

        inorder(root.left);

        if (prev != null && prev.val >= root.val) {
            if (first == null)
                first = prev;
            second = root;
        }
        prev = root;

        inorder(root.right);
    }

    // helper to print the tree in inorder
    private static void print(TreeNode root) {
        if (root == null)
            return;
        print(root.left);
        System.out.print(root.val + " ");
        print(root.right);
    }

    public static void main(String[] args) {
        // two breaks: [3,1,4,null,null,2]
        TreeNode a = new TreeNode(3);
        a.left = new TreeNode(1);
        a.right = new TreeNode(4);
        a.right.left = new TreeNode(2);

        recoverTree(a);
        print(a); // Expected: 1 2 3 4
        System.out.println();

        // one break: neighbours swapped
        TreeNode b = new TreeNode(1);
        b.left = new TreeNode(2);

        recoverTree(b);
        print(b); // Expected: 1 2
        System.out.println();
    }
}
