package patterns.trees.binarytree.traversal;

public class PopulatingNextRightPointers {

    /*
     * Problem : Populating Next Right Pointers in Each Node
     * LeetCode : #116
     * Link:
     * https://leetcode.com/problems/populating-next-right-pointers-in-each-node/
     * Pattern : Binary Tree DFS (Recursive Tree Traversal + Next Pointers)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used recursive DFS to connect nodes at the same level.
     *
     * - First, check if the current node is null.
     * - If the current node has no left child, return it.
     * - Connect the left child to the right child:
     * root.left.next = root.right.
     *
     * - If the current node has a next pointer, connect its
     * right child to the left child of the next parent:
     * root.right.next = root.next.left.
     *
     * - Recursively process the left and right subtrees.
     *
     * Why It Works:
     * This approach relies on the tree being a PERFECT binary tree.
     *
     * A perfect binary tree guarantees:
     * - Every internal node has exactly two children.
     * - All leaf nodes are at the same level.
     *
     * Therefore:
     * - The left child is always connected to its right sibling.
     * - The right child can be connected to the left child of
     * the current node's next parent.
     *
     * Example:
     *
     * 1
     * / \
     * 2 3
     * / \ / \
     * 4 5 6 7
     *
     * Connections:
     * Level 0: 1 -> null
     * Level 1: 2 -> 3 -> null
     * Level 2: 4 -> 5 -> 6 -> 7 -> null
     *
     * Pattern Insight:
     * Use already-established next pointers to connect
     * nodes across different parent subtrees.
     *
     * Key idea:
     * - Left child connects to right child.
     * - Right child connects to the next parent's left child.
     * - Process the tree recursively.
     * - No Queue or HashMap is required.
     * - Uses constant auxiliary space apart from recursion.
     *
     * Important:
     * This approach works only for LeetCode #116 because
     * the tree is guaranteed to be perfect.
     *
     * It does NOT work for #117, where nodes may have
     * missing children.
     *
     * Mistake I Made:
     * - Initially confused this approach with #117.
     * - The connection root.right.next = root.next.left
     * assumes that the next parent has a left child.
     * - This assumption is guaranteed in a perfect binary tree
     * but not in an arbitrary binary tree.
     *
     * Time Complexity: O(n) // Each node is visited once.
     * Space Complexity: O(h) // Recursion stack, O(log n) for
     * // a perfect binary tree.
     */

    static class Node {
        public int val;
        public Node left;
        public Node right;
        public Node next;

        public Node() {
        }

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node left, Node right, Node next) {
            this.val = val;
            this.left = left;
            this.right = right;
            this.next = next;
        }
    }

    public Node connect(Node root) {

        if (root == null) {
            return null;
        }

        // Leaf nodes do not need further connections.
        if (root.left == null) {
            return root;
        }

        // Connect left child to right child.
        root.left.next = root.right;

        // Connect right child to the next parent's left child.
        if (root.next != null) {
            root.right.next = root.next.left;
        }

        // Recursively process left and right subtrees.
        connect(root.left);
        connect(root.right);

        return root;
    }

    // ---------- Helpers for main ----------

    private static void printLevels(Node root) {

        Node levelStart = root;

        while (levelStart != null) {

            Node curr = levelStart;

            while (curr != null) {
                System.out.print(curr.val + " -> ");
                curr = curr.next;
            }

            System.out.println("null");

            levelStart = levelStart.left;
        }
    }

    public static void main(String[] args) {

        /*
         * 1
         * / \
         * 2 3
         * / \ / \
         * 4 5 6 7
         */

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        PopulatingNextRightPointers solution = new PopulatingNextRightPointers();

        solution.connect(root);

        // Expected:
        // 1 -> null
        // 2 -> 3 -> null
        // 4 -> 5 -> 6 -> 7 -> null

        printLevels(root);
    }
}