package patterns.trees.binarytree.traversal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class NAryTreeLevelOrderTraversal {
    /*-
     * Problem : N-ary Tree Level Order Traversal
     * LeetCode : #429
     * Link:
     * https://leetcode.com/problems/n-ary-tree-level-order-traversal/
     * Pattern : BFS (Level by Level using Queue)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Same as Binary Tree Level Order (#102), but loop over
     * all children instead of left and right.
     * - If root is null, return an empty list.
     * - Put root in the queue.
     * - Read queue.size(), the number of nodes in the
     *   current level.
     * - Poll that many nodes, add their values to level,
     *   and offer all their children.
     * - Add level to the result.
     *
     * Why It Works:
     * A queue is first in, first out, so all nodes of one
     * level leave before any node of the next. At the start
     * of each outer iteration the queue holds exactly one
     * level.
     *
     * Dry run for [1,null,3,2,4,null,5,6]:
     *
     *         1
     *       / | \
     *      3  2  4
     *     / \
     *    5   6
     *
     * queue      size   level      result
     * [1]        1      [1]        [[1]]
     * [3,2,4]    3      [3,2,4]    [[1],[3,2,4]]
     * [5,6]      2      [5,6]      [[1],[3,2,4],[5,6]]
     *
     * Result: [[1],[3,2,4],[5,6]]
     *
     * Pattern Insight:
     * Level order works for any tree shape.
     * Key idea:
     * - Fix size before the inner loop.
     * - Only the way children are added changes.
     * Compare with #102: two if checks become one for loop
     * over node.children.
     *
     * Mistake I Made:
     * - Wrote list.add(node.val) instead of level.add().
     * - Missed the root == null check, which causes a
     *   NullPointerException on an empty tree.
     *
     * Time Complexity: O(n) // every node is visited once
     * Space Complexity: O(n) // queue holds up to one full level
     */

    static class Node {
        public int val;
        public List<Node> children = new ArrayList<>();

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, List<Node> children) {
            this.val = val;
            this.children = children;
        }
    }

    // Return node values level by level.

    public static List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> list = new ArrayList<>();

        // empty tree
        if (root == null)
            return list;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size(); // nodes in this level
            List<Integer> level = new ArrayList<>();

            while (size > 0) {
                Node node = queue.poll();
                level.add(node.val);

                // queue the next level
                for (Node child : node.children) {
                    if (child != null)
                        queue.offer(child);
                }
                size--;
            }

            list.add(level);
        }

        return list;
    }

    public static void main(String[] args) {
        Node three = new Node(3, Arrays.asList(new Node(5), new Node(6)));
        Node root = new Node(1, Arrays.asList(three, new Node(2), new Node(4)));

        System.out.println(levelOrder(root));
        // Expected: [[1], [3, 2, 4], [5, 6]]
    }
}