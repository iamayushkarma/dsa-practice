package patterns.trees.bst;

public class InsertIntoBinarySearchTree {
    /*
     * Problem : Insert into a Binary Search Tree
     * LeetCode : #701
     * Link:
     * https://leetcode.com/problems/insert-into-a-binary-search-tree/
     * Pattern : BST DFS (Return Updated Subtree Root)
     * Difficulty : Medium
     * Date Solved: 27-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used a helper that checked for a null child on each side,
     * attached the new node there, or else recursed further.
     * It worked, but repeated the same logic for both sides.
     *
     * Optimal Approach:
     * Let the function return the root of the updated subtree.
     * - If root is null, return the new node.
     * - If val is smaller, insert into the left subtree,
     * otherwise into the right.
     * - Assign the result back to that child and return root.
     *
     * Why It Works:
     * BST ordering gives exactly one side to follow, so we end
     * at an empty spot where val keeps the tree valid.
     * Existing links are reassigned to the same nodes.
     *
     * Example: root = [4,2,7,1,3], val = 5
     *
     * 4 5 > 4 -> go right
     * / \
     * 2 7 5 < 7 -> go left (empty)
     * / \ /
     * 1 3 5 new node placed here
     *
     * Result: [4,2,7,1,3,5]
     *
     * Pattern Insight:
     * "Modify a tree" is a trigger for
     * root.child = recurse(root.child).
     *
     * Mistake I Made:
     * - Recursed without using the returned node, so needed
     * extra null checks and duplicate code
     *
     * Time Complexity: O(h) // O(n) if the tree is skewed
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

    public static TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null)
            return new TreeNode(val);

        if (val < root.val)
            root.left = insertIntoBST(root.left, val);
        else
            root.right = insertIntoBST(root.right, val);

        return root;
    }

    // helper to print the tree in sorted order
    private static void inorder(TreeNode root) {
        if (root == null)
            return;
        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        root = insertIntoBST(root, 5);
        inorder(root); // Expected: 1 2 3 4 5 7
        System.out.println();

        System.out.println(insertIntoBST(null, 5).val); // Expected: 5
    }
}