package patterns.trees.binarytree.paths;

public class CountGoodNodes {

    /*
     * Problem: Count Good Nodes in Binary Tree
     * LeetCode: 1448
     * Link: https://leetcode.com/problems/count-good-nodes-in-binary-tree/
     * Pattern: DFS / Preorder Traversal
     * Difficulty: Medium
     * Date Solved: 26-Dec-2026
     *
     * Revision: [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * 1. Start traversal from the root with Integer.MIN_VALUE as the
     * maximum value seen along the current path.
     * 2. For every node, check whether its value is greater than
     * or equal to the maximum value seen so far.
     * 3. If yes, count it as a good node.
     * 4. Update the maximum value before exploring its children.
     * 5. Recursively count good nodes in the left and right subtrees.
     *
     * Why It Works:
     * A node is good if no node on the path from root to that node
     * has a value greater than it.
     *
     * Since currMax stores the maximum value encountered on the
     * current path, comparing root.val >= currMax correctly
     * identifies good nodes.
     *
     * Pattern Insight:
     * In tree DFS problems involving path conditions, pass the
     * required path information as a parameter to recursive calls.
     *
     * Mistake I Made:
     * Make sure to update currMax before traversing the children.
     * Otherwise, child nodes won't consider the current node's value.
     *
     * Time Complexity: O(n)
     * Every node is visited exactly once.
     *
     * Space Complexity: O(h)
     * Recursive call stack, where h is the height of the tree.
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

    public int goodNodes(TreeNode root) {
        int current = Integer.MIN_VALUE;
        return count(root, current);
    }

    private int count(TreeNode root, int currMax) {
        if (root == null)
            return 0;

        int good = root.val >= currMax ? 1 : 0;

        currMax = Math.max(currMax, root.val);

        return good
                + count(root.left, currMax)
                + count(root.right, currMax);
    }

    public static void main(String[] args) {
        CountGoodNodes solution = new CountGoodNodes();

        TreeNode root = new TreeNode(
                3,
                new TreeNode(1,
                        new TreeNode(3),
                        null),
                new TreeNode(4,
                        new TreeNode(1),
                        new TreeNode(5)));

        System.out.println(solution.goodNodes(root)); // Expected: 4
    }
}