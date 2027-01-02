package patterns.trees.binarytree.paths;

import java.util.*;

public class AllNodesDistanceKInBinaryTree {

    /*
     * Problem : All Nodes Distance K in Binary Tree
     * LeetCode : #863
     * Link:
     * https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/
     * Pattern : Binary Tree BFS (Parent Mapping + Multi-source Distance Traversal)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used BFS with a parent mapping to convert the binary tree
     * into an undirected graph.
     *
     * Step 1: Build Parent Mapping
     * - Perform BFS from the root.
     * - Store each child and its parent in a HashMap.
     * - map stores <child, parent>.
     *
     * Step 2: BFS from Target
     * - Start BFS from the target node.
     * - Maintain a visited HashSet to avoid visiting nodes twice.
     * - For every node, explore three possible directions:
     * 1. Left child.
     * 2. Right child.
     * 3. Parent.
     *
     * Step 3: Find Nodes at Distance K
     * - Process the queue level by level.
     * - Each BFS level represents one unit of distance.
     * - Stop after processing K levels.
     * - All remaining nodes in the queue are at distance K.
     *
     * Why It Works:
     * A binary tree normally allows traversal from parent to child,
     * but not directly from child to parent.
     *
     * The parent map provides the missing upward connection.
     *
     * Once parent references are available, every node can reach
     * its neighbors in three directions:
     * Left, Right, and Parent.
     *
     * BFS guarantees that nodes are visited in increasing order
     * of distance from the target.
     *
     * Therefore, after K BFS levels, all remaining nodes are
     * exactly K edges away from the target.
     *
     * Example:
     *
     * 3
     * / \
     * 5 1
     * / \ / \
     * 6 2 0 8
     * / \
     * 7 4
     *
     * Target = 5, K = 2
     *
     * Distance 0: [5]
     * Distance 1: [6, 2, 3]
     * Distance 2: [7, 4, 1]
     *
     * Answer: [7, 4, 1]
     *
     * Pattern Insight:
     * Combine tree traversal with graph traversal.
     *
     * Key idea:
     * - A tree can be treated as an undirected graph using
     * parent-child connections.
     * - Parent mapping allows upward traversal.
     * - BFS is useful when finding nodes at a specific distance.
     * - A visited set prevents revisiting nodes and infinite traversal.
     * - Processing BFS level by level makes distance tracking easy.
     *
     * Mistake I Made:
     * - None recorded.
     *
     * Time Complexity: O(n)
     * Building the parent map takes O(n).
     * BFS from the target visits each node at most once.
     *
     * Space Complexity: O(n)
     * Parent HashMap + visited HashSet + BFS Queue.
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {

        List<Integer> list = new ArrayList<>();

        if (root == null)
            return list;

        Map<TreeNode, TreeNode> map = new HashMap<>();
        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        // Step 1: Build parent mapping using BFS.
        queue.offer(root);

        while (!queue.isEmpty()) {

            TreeNode head = queue.poll();

            if (head.left != null) {
                queue.offer(head.left);
                map.put(head.left, head);
            }

            if (head.right != null) {
                queue.offer(head.right);
                map.put(head.right, head);
            }
        }

        // Step 2: Start BFS from target.
        queue.offer(target);
        visited.add(target);

        int count = 0;

        // Step 3: Process nodes until distance K.
        while (count < k && !queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                TreeNode node = queue.poll();

                if (node.left != null && visited.add(node.left)) {
                    queue.offer(node.left);
                }

                if (node.right != null && visited.add(node.right)) {
                    queue.offer(node.right);
                }

                TreeNode parent = map.get(node);

                if (parent != null && visited.add(parent)) {
                    queue.offer(parent);
                }
            }

            count++;
        }

        // Remaining queue nodes are at distance K.
        for (TreeNode node : queue) {
            list.add(node.val);
        }

        return list;
    }

    // ---------- Helpers for main ----------

    public static void main(String[] args) {

        /*
         * 3
         * / \
         * 5 1
         * / \ / \
         * 6 2 0 8
         * / \
         * 7 4
         */

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);

        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        TreeNode target = root.left;
        int k = 2;

        AllNodesDistanceKInBinaryTree solution = new AllNodesDistanceKInBinaryTree();

        List<Integer> result = solution.distanceK(root, target, k);

        // Expected: [7, 4, 1]
        System.out.println("Nodes at distance " + k + ": " + result);
    }
}