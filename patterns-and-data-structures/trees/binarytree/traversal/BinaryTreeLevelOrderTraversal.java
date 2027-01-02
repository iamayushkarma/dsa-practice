package patterns.trees.binarytree.traversal;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeLevelOrderTraversal {
    /*-
     * Problem : Binary Tree Level Order Traversal
     * LeetCode : #102
     * Link:
     * https://leetcode.com/problems/binary-tree-level-order-traversal/
     * Pattern : BFS (Level by Level using Queue)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Visit the tree level by level using a queue.
     * - If root is null, return an empty list.
     * - Put root in the queue.
     * - Read queue.size(), which is the number of nodes in
     *   the current level.
     * - Poll exactly that many nodes, add their values to
     *   level, and offer their non-null children.
     * - Add level to the result.
     *
     * Why It Works:
     * A queue is first in, first out, so all nodes of one
     * level leave before any node of the next. At the start
     * of each while iteration the queue holds exactly one
     * level, so size separates the levels.
     *
     * Dry run for [3,9,20,null,null,15,7]:
     *
     *        3
     *       / \
     *      9   20
     *         /  \
     *        15   7
     *
     * queue      size   level      result
     * [3]        1      [3]        [[3]]
     * [9,20]     2      [9,20]     [[3],[9,20]]
     * [15,7]     2      [15,7]     [[3],[9,20],[15,7]]
     *
     * Result: [[3],[9,20],[15,7]]
     *
     * Pattern Insight:
     * This is the base template for level order problems.
     * Key idea:
     * - Fix size before the inner loop, because the queue
     *   grows while looping.
     * - Change what you do with each level to solve
     *   #107, #637, #515, #199 and #103.
     *
     * Mistake I Made:
     * - Used new ArrayList<>() for a Queue. Use LinkedList
     *   or ArrayDeque.
     * - Wrote pool() instead of poll().
     * - Missed the root == null check, which causes a
     *   NullPointerException on an empty tree.
     *
     * Time Complexity: O(n) // every node is visited once
     * Space Complexity: O(n) // queue holds up to one full level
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

    // Return node values level by level, left to right.

    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();

        // empty tree
        if (root == null)
            return list;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size(); // nodes in this level
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);

                // queue the next level
                if (node.left != null)
                    queue.offer(node.left);
                if (node.right != null)
                    queue.offer(node.right);
            }

            list.add(level);
        }

        return list;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));

        System.out.println(levelOrder(root));
        // Expected: [[3], [9, 20], [15, 7]]
    }
}
