package patterns.trees.binarytree.construction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ConstructBinaryTreeFromInorderAndPostorder {
    /*
     * Problem : Construct Binary Tree from Inorder and Postorder Traversal
     * LeetCode : #106
     * Link:
     * https://leetcode.com/problems/construct-binary-tree-from-inorder-and-
     * postorder-traversal/
     * Pattern : Binary Tree DFS (Divide by Root + HashMap of Inorder Indexes)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used recursion on index ranges, with a map from each
     * inorder value to its index.
     *
     * - The LAST element of the current postorder range is
     * the root, so traverse postorder backwards.
     * - Look up its position (rootIndex) in inorder using the map.
     * - Everything left of rootIndex in inorder is the left subtree.
     * - Everything right of rootIndex in inorder is the right subtree.
     *
     * - leftSubTreeLen = rootIndex - inorderStIdx.
     * - rightSubTreeLen = inorderEndIdx - rootIndex.
     *
     * Since postorder is Left -> Right -> Root:
     * When traversing backwards, the order becomes Root -> Right -> Left.
     *
     * - Right child:
     * postorder [st - 1, st - rightLen]
     * inorder [rootIndex + 1, inorderEnd]
     *
     * - Left child:
     * postorder [st - rightLen - 1,
     * st - rightLen - leftLen]
     * inorder [inorderSt, rootIndex - 1]
     *
     * - If an inorder range becomes empty (start > end),
     * or a postorder range becomes empty (start < end),
     * return null.
     *
     * Why It Works:
     * Postorder is Left -> Right -> Root, so its last element
     * is always the root of the current subtree.
     *
     * Inorder is Left -> Root -> Right, so the root's position
     * splits the array into left and right subtrees.
     *
     * Their sizes tell us exactly which elements belong to
     * each subtree in postorder.
     *
     * By traversing postorder backwards, we process the root
     * first, then its right subtree, and finally its left subtree.
     *
     * Example:
     * inorder = [9,3,15,20,7]
     * postorder = [9,15,7,20,3]
     *
     * root = 3, rootIndex = 1 in inorder
     * left size = 1 -> [9]
     * right size = 3 -> [15,20,7]
     *
     * 3
     * /
     * 9 20
     * /
     * 15 7
     *
     * Pattern Insight:
     * Build a tree by splitting traversal arrays.
     *
     * Key idea:
     * - Inorder gives the SPLIT.
     * - Postorder gives the ROOT (last element).
     * - Traverse postorder BACKWARDS to process Root -> Right -> Left.
     * - A HashMap provides O(1) inorder root-index lookup.
     * - Work with index ranges instead of copying subarrays.
     * - Inorder ranges are ascending, but postorder ranges
     * are descending because we traverse backwards.
     *
     * - The same idea builds a tree from preorder + inorder (#105).
     * There, the root is the FIRST element of preorder.
     *
     * Mistake I Made:
     * - Used an incorrect base condition for postorder ranges.
     * Since postorder is traversed backwards, the condition
     * must be postorderStIdx < postorderEndIdx.
     *
     * - It is important to pass the postorder indexes in
     * descending order, not ascending order.
     *
     * Time Complexity: O(n) // Each node built once, O(1) map lookup.
     * Space Complexity: O(n) // HashMap + recursion stack (up to n).
     */

    // Rebuild the binary tree from its inorder and postorder traversals.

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

    public static TreeNode buildTree(int[] inorder, int[] postorder) {

        int inorderLen = inorder.length - 1;
        int postorderLen = postorder.length - 1;

        HashMap<Integer, Integer> map = new HashMap<>();

        // Map inorder values with their indexes.
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        // Start from the last element of postorder.
        TreeNode root = constructTree(
                inorder, postorder, map,
                0, inorderLen,
                postorderLen, 0);

        return root;
    }

    private static TreeNode constructTree(
            int[] inorder,
            int[] postorder,
            HashMap<Integer, Integer> map,
            int inorderStIdx,
            int inorderEndIdx,
            int postorderStIdx,
            int postorderEndIdx) {

        // Base case: empty inorder or postorder range.
        if (inorderStIdx > inorderEndIdx ||
                postorderStIdx < postorderEndIdx) {
            return null;
        }

        // Last element of postorder is the root.
        TreeNode root = new TreeNode(postorder[postorderStIdx]);

        int rootIndex = map.get(postorder[postorderStIdx]);

        int leftSubTreeLen = rootIndex - inorderStIdx;
        int rightSubTreeLen = inorderEndIdx - rootIndex;

        // Build left subtree.
        root.left = constructTree(
                inorder, postorder, map,
                inorderStIdx,
                rootIndex - 1,
                postorderStIdx - rightSubTreeLen - 1,
                postorderStIdx - rightSubTreeLen - leftSubTreeLen);

        // Build right subtree.
        root.right = constructTree(
                inorder, postorder, map,
                rootIndex + 1,
                inorderEndIdx,
                postorderStIdx - 1,
                postorderStIdx - rightSubTreeLen);

        return root;
    }

    // ---------- Helpers for main ----------

    private static void inorderOf(TreeNode node, List<Integer> out) {
        if (node == null)
            return;

        inorderOf(node.left, out);
        out.add(node.val);
        inorderOf(node.right, out);
    }

    private static void postorderOf(TreeNode node, List<Integer> out) {
        if (node == null)
            return;

        postorderOf(node.left, out);
        postorderOf(node.right, out);
        out.add(node.val);
    }

    public static void main(String[] args) {

        int[] inorder = { 9, 3, 15, 20, 7 };
        int[] postorder = { 9, 15, 7, 20, 3 };

        TreeNode root = buildTree(inorder, postorder);

        List<Integer> in = new ArrayList<>();
        List<Integer> post = new ArrayList<>();

        inorderOf(root, in);
        postorderOf(root, post);

        // Rebuilt tree must give back the same two traversals.
        System.out.println("inorder:   " + in);
        // Expected: [9, 3, 15, 20, 7]

        System.out.println("postorder: " + post);
        // Expected: [9, 15, 7, 20, 3]
    }
}