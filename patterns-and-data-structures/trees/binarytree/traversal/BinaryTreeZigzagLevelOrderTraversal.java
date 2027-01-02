package patterns.trees.binarytree.traversal;

import java.util.*;

public class BinaryTreeZigzagLevelOrderTraversal {
    /*-
     * Problem : Binary Tree Zigzag Level Order Traversal
     * LeetCode : #103
     * Link:
     * https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/
     * Pattern : BFS (Level Order Traversal + Zigzag)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Use BFS with a queue to traverse the tree level by level.
     * - If root is null, return an empty list.
     * - Process all nodes belonging to the current level.
     * - Use a boolean variable to track the traversal direction.
     * - If leftToRight is true, insert values at the beginning.
     * - Otherwise, insert values at the end.
     * - Add the completed level to the result.
     * - Toggle the direction after every level.
     *
     * Why It Works:
     * BFS processes nodes level by level.
     * The queue always maintains normal left-to-right traversal.
     * LinkedList controls the output order:
     * - addLast() maintains left-to-right order.
     * - addFirst() creates right-to-left order.
     * Toggling the direction after each level produces
     * the required zigzag traversal.
     *
     * Dry Run for [3,9,20,null,null,15,7]:
     *
     *          3
     *         / 
     *        9   20
     *           / 
     *          15  7
     *
     * Level    BFS Order    Output
     * 1        3            [3]
     * 2        9, 20        [20, 9]
     * 3        15, 7        [15, 7]
     *
     * Result: [[3], [20, 9], [15, 7]]
     *
     * Pattern Insight:
     * This is BFS (Level Order Traversal).
     * Key idea:
     * - Queue handles node traversal.
     * - LinkedList handles zigzag ordering.
     * - addFirst() inserts at the beginning.
     * - addLast() inserts at the end.
     * - Direction changes after every level, not every node.
     * - No need to reverse the completed level.
     *
     * Related Problems:
     * - #102 Binary Tree Level Order Traversal
     * - #107 Binary Tree Level Order Traversal II
     * - #199 Binary Tree Right Side View
     *
     * Mistake I Made:
     * - Initially used i % 2 to determine traversal direction.
     * - But i represents the node index, not the level.
     * - Direction must change after processing an entire level.
     * - Also, List<Integer> does not provide addFirst()
     *   or addLast(). Use LinkedList<Integer>.
     *
     * Time Complexity: O(n) // every node is visited once
     * Space Complexity: O(n) // queue and result storage
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    // Traverse the tree level by level in zigzag order.

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        // base case: empty tree
        if (root == null)
            return list;

        queue.offer(root);
        boolean leftToRight = false;

        while (!queue.isEmpty()) {
            int size = queue.size();
            LinkedList<Integer> level = new LinkedList<>();

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();

                // control output direction
                if (leftToRight) {
                    level.addFirst(node.val);
                } else {
                    level.addLast(node.val);
                }

                // maintain normal BFS insertion order
                if (node.left != null)
                    queue.offer(node.left);

                if (node.right != null)
                    queue.offer(node.right);
            }

            list.add(level);

            // toggle direction for the next level
            leftToRight = !leftToRight;
        }

        return list;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));

        System.out.println(zigzagLevelOrder(root));
        // Expected: [[3], [20, 9], [15, 7]]
    }
}