package patterns.trees.binarytree.traversal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BinaryTreeRightSideView {
    /*
     * Problem : Binary Tree Right Side View
     * LeetCode : #199
     * Link:
     * https://leetcode.com/problems/binary-tree-right-side-view/
     * Pattern : Binary Tree DFS (Right First + Level Tracking)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used DFS that visits the right child before the left, with a
     * map that remembers which levels already have an answer.
     * - Carry the current level in the recursion (root = 0).
     * - At each node, if its level has no entry in the map, this is
     * the first node seen at that level, so it is the rightmost:
     * add its value to the list and mark the level as taken.
     * - Recurse into the right child first, then the left child,
     * both with level + 1.
     *
     * Why It Works:
     * Going right before left means the first node reached on any
     * level is the rightmost node of that level. Once a level is
     * marked, every later node on it is hidden behind that node, so
     * it is skipped. A deeper left node still gets picked up when
     * its level has not been seen yet, which covers the case where
     * the left side is deeper than the right.
     *
     * Example: root = [1,2,3,null,5,null,4]
     *
     *          1       level 0 -> 1
     *         / \
     *        2   3     level 1 -> 3 (right visited first)
     *         \   \
     *          5   4   level 2 -> 4 (5 is skipped, level taken)
     *
     * Result: [1, 3, 4]
     *
     * Example where the left side is deeper: root = [1,2,3,4]
     *
     *          1       level 0 -> 1
     *         / \
     *        2   3     level 1 -> 3
     *       /
     *      4           level 2 -> 4 (no right node here, so the left one shows)
     *
     * Result: [1, 3, 4]
     *
     * Pattern Insight:
     * First node per level, visiting in a chosen order.
     * Key idea:
     * - Right-first DFS gives the right side view. Left-first DFS
     * would give the left side view.
     * - Mark a level as taken at the moment you ADD its node.
     * - Optional simplification: no map is needed, because a node is
     * the first on its level exactly when level == list.size().
     * - The BFS version takes the last node of each level (#102 style).
     *
     * Mistake I Made:
     * - Used map.get(level) on a level that was never stored, which
     * returns null and throws NullPointerException when unboxed
     * (use getOrDefault).
     * - Marked level + 1 as taken only when the current node had a
     * right child, instead of marking a level when its node is
     * added, so levels reached only through left children had no
     * entry, and a marked level could hide its own node.
     *
     * Time Complexity: O(n) // each node visited once
     * Space Complexity: O(h) // recursion depth + map with one entry per level
     */

    // Return the values of the nodes visible when looking at the tree from the right.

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

    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        HashMap<Integer, Boolean> map = new HashMap<>();
        map.put(0, false);

        calRightSideView(root, list, map, 0);

        return list;
    }

    private static void calRightSideView(TreeNode root, List<Integer> list, HashMap<Integer, Boolean> map,
            int level) {

        if (root == null)
            return;

        // first node seen on this level (right side first): it is visible
        if (!map.getOrDefault(level, false)) {
            list.add(root.val);
            map.put(level, true);
        }

        // right first, so the rightmost node of each level is reached first
        calRightSideView(root.right, list, map, level + 1);
        calRightSideView(root.left, list, map, level + 1);

    }

    public static void main(String[] args) {
        //      1
        //     / \
        //    2   3
        //     \   \
        //      5   4
        TreeNode root = new TreeNode(1,
                new TreeNode(2, null, new TreeNode(5)),
                new TreeNode(3, null, new TreeNode(4)));

        System.out.println(rightSideView(root));
        // Expected: [1, 3, 4]

        //      1
        //     / \
        //    2   3
        //   /
        //  4
        TreeNode leftDeeper = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), null),
                new TreeNode(3));

        System.out.println(rightSideView(leftDeeper));
        // Expected: [1, 3, 4]
    }
}
