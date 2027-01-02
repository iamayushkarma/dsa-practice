package patterns.trees.bst;

public class DeleteNodeInBST {
    /*
     * Problem : Delete Node in a BST
     * LeetCode : #450
     * Link:
     * https://leetcode.com/problems/delete-node-in-a-bst/
     * Pattern : BST DFS (Return Updated Subtree Root)
     * Difficulty : Medium
     * Date Solved: 27-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Search for the key using BST order, then handle the
     * cases: leaf, one child, two children.
     * - Leaf: return null.
     * - One child: return that child.
     * - Two children: copy the inorder successor's value,
     * then delete the successor from the right subtree.
     *
     * Why It Works:
     * The successor is the smallest value in the right subtree,
     * so it is larger than everything on the left and smaller
     * than the rest on the right. It has no left child, so
     * deleting it falls into an easy case.
     *
     * Example: root = [5,3,6,2,4,null,7], key = 3
     *
     * 5 3 has two children
     * / \ successor = 4
     * 3 6 copy 4 into the node,
     * / \ \ then delete old 4
     * 2 4 7
     *
     * Result: [5,4,6,2,null,null,7]
     *
     * Pattern Insight:
     * "Modify a tree" is a trigger for
     * root.child = recurse(root.child).
     *
     * Mistake I Made:
     * - Ignored the returned node from recursive calls
     * - Looped while temp != null, so findSuccessor returned
     * null
     *
     * Time Complexity: O(h) // search + successor walk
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

    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null)
            return root;

        if (key > root.val)
            root.right = deleteNode(root.right, key);
        else if (key < root.val)
            root.left = deleteNode(root.left, key);
        else {
            // deletion for leaf node
            if (root.left == null && root.right == null)
                return null;

            // deletion with one child
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            // deletion if both children are present
            else {
                TreeNode temp = findSuccessor(root.right);
                root.val = temp.val;
                root.right = deleteNode(root.right, temp.val);
            }
        }

        return root;
    }

    // smallest node in the given subtree
    private static TreeNode findSuccessor(TreeNode temp) {
        while (temp.left != null) {
            temp = temp.left;
        }
        return temp;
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
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(7);

        root = deleteNode(root, 3); // two children
        inorder(root); // Expected: 2 4 5 6 7
        System.out.println();

        root = deleteNode(root, 7); // leaf
        inorder(root); // Expected: 2 4 5 6
        System.out.println();

        root = deleteNode(root, 5); // root
        inorder(root); // Expected: 2 4 6
        System.out.println();

        root = deleteNode(root, 100); // missing key
        inorder(root); // Expected: 2 4 6
        System.out.println();
    }
}