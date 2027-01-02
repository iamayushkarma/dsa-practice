package patterns.trees.binarytree.construction;

public class FlattenBinaryTreeToLinkedList {

    /*
     * Problem : Flatten Binary Tree to Linked List
     * LeetCode : #114
     * Link:
     * https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
     * Pattern : Binary Tree DFS (Reverse Preorder Traversal)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used reverse preorder traversal (Right -> Left -> Root)
     * with a class-level prev pointer.
     *
     * - First recursively process the right subtree.
     * - Then recursively process the left subtree.
     * - Once both subtrees are processed, connect the current
     * node's right pointer to the previously processed node.
     * - Set the current node's left pointer to null.
     * - Update prev to the current node.
     *
     * Why It Works:
     * Normal preorder traversal is Root -> Left -> Right.
     *
     * Since we need to construct the flattened linked list
     * backwards, we use reverse preorder:
     * Right -> Left -> Root.
     *
     * When processing a node, its previously processed node
     * is exactly the next node that should appear in its
     * flattened right chain.
     *
     * Example:
     *
     * 1
     * / \
     * 2 5
     * / \ \
     * 3 4 6
     *
     * Reverse preorder: 6 -> 5 -> 4 -> 3 -> 2 -> 1
     *
     * Final flattened tree:
     *
     * 1
     * \
     * 2
     * \
     * 3
     * \
     * 4
     * \
     * 5
     * \
     * 6
     *
     * Pattern Insight:
     * Reverse traversal helps construct a linked structure
     * from right to left.
     *
     * Key idea:
     * - Use Right -> Left -> Root instead of normal preorder.
     * - Maintain a prev pointer to track the previously processed node.
     * - Connect root.right = prev.
     * - Always set root.left = null.
     * - A class-level variable is required because the updated
     * prev reference must be shared across recursive calls.
     *
     * Mistake I Made:
     * - Initially passed prev as a method parameter.
     * Java passes object references by value, so updating
     * prev inside the helper did not update the caller's
     * reference.
     *
     * - Fixed it by declaring prev as a class-level variable.
     *
     * Time Complexity: O(n) // Every node is visited exactly once.
     * Space Complexity: O(h) // Recursion stack, h = tree height.
     * // Worst case O(n), balanced O(log n).
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    private TreeNode prev = null;

    public void flatten(TreeNode root) {

        if (root == null)
            return;

        // Reverse preorder: Right -> Left -> Root.
        flatten(root.right);
        flatten(root.left);

        // Connect current node to the previously processed node.
        root.right = prev;

        // Flattened tree must not contain left pointers.
        root.left = null;

        // Update the previously processed node.
        prev = root;
    }

    // ---------- Helper for main ----------

    private static void printFlattenedTree(TreeNode root) {

        while (root != null) {
            System.out.print(root.val);

            if (root.right != null)
                System.out.print(" -> ");

            root = root.right;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        /*
         * 1
         * / \
         * 2 5
         * / \ \
         * 3 4 6
         */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(5);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);

        root.right.right = new TreeNode(6);

        FlattenBinaryTreeToLinkedList solution = new FlattenBinaryTreeToLinkedList();

        solution.flatten(root);

        // Expected: 1 -> 2 -> 3 -> 4 -> 5 -> 6
        printFlattenedTree(root);
    }
}