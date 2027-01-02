package patterns.trees.binarytree.construction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ConstructBinaryTree {
    /*
     * Problem : Construct Binary Tree from Preorder and Inorder Traversal
     * LeetCode : #105
     * Link:
     * https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder
     * -traversal/
     * Pattern : Binary Tree DFS (Divide by Root + HashMap of Inorder Indexes)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used recursion on index ranges, with a map from each
     * inorder value to its index.
     * - The first element of the preorder range is the root.
     * - Look up its position (rootIndex) in the inorder array
     * with the map.
     * - Everything left of rootIndex in inorder is the left
     * subtree, everything right of it is the right subtree.
     * - leftSubTreeLen = rootIndex - inorderStIdx.
     * - Left child: preorder [st + 1, st + leftLen],
     * inorder [inorderSt, rootIndex - 1].
     * - Right child: preorder [st + leftLen + 1, end],
     * inorder [rootIndex + 1, inorderEnd].
     * - If a range is empty (start > end), return null.
     *
     * Why It Works:
     * Preorder is root, left subtree, right subtree, so its
     * first element is always the root of the current range.
     * Inorder is left subtree, root, right subtree, so the
     * root's position splits it into the two subtrees and tells
     * how many nodes each side has. Those sizes tell where the
     * left and right parts sit inside the preorder range, and the
     * same step repeats on each part.
     *
     * Example: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
     *
     * root = 3, rootIndex = 1 in inorder
     * left size = 1 -> preorder [9], inorder [9]
     * right size = 3 -> preorder [20,15,7], inorder [15,20,7]
     *
     * 3
     * / \
     * 9 20 root 20, rootIndex = 3
     * / \ left size = 1 -> [15], right size = 1 -> [7]
     * 15 7
     *
     * Pattern Insight:
     * Build a tree by splitting traversal arrays.
     * Key idea:
     * - Preorder gives the ROOT, inorder gives the SPLIT.
     * - A HashMap turns "find the root in inorder" from O(n)
     * into O(1), so the whole build is O(n) instead of O(n^2).
     * - Work with index ranges, never copy subarrays.
     * - Keep every range inclusive, including the first call
     * (length - 1, not length).
     * - The same idea builds the tree from inorder + postorder
     * (#106): there the root is the LAST element of postorder.
     *
     * Mistake I Made:
     * - Created the node with map.get(...), which is the inorder
     * INDEX, instead of the value preorder[start].
     * - Passed length as the end index in the first call while the
     * ranges are inclusive, so the right subtree size was one too
     * big and preorder[length] went out of bounds.
     *
     * Time Complexity: O(n) // each node built once, O(1) map lookup
     * Space Complexity: O(n) // map + recursion depth (up to n for a skewed tree)
     */

    // Rebuild the binary tree from its preorder and inorder traversals.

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

    public static TreeNode buildTree(int[] preorder, int[] inorder) {

        int preorderLen = preorder.length - 1;
        int inorderLen = inorder.length - 1;

        HashMap<Integer, Integer> map = new HashMap<>();
        // map the in-order values with their indexs

        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        TreeNode root = constructTree(preorder, inorder, map, 0, preorderLen, 0, inorderLen);

        return root;
    }

    private static TreeNode constructTree(int[] preorder, int[] inorder, HashMap<Integer, Integer> map,
            int preorderStIdx, int preorderEndIdx, int inorderStIdx, int inorderEndIdx) {

        // base case -> if start indexes surpasses end indexex
        if (preorderStIdx > preorderEndIdx || inorderStIdx > inorderEndIdx)
            return null;

        TreeNode root = new TreeNode(preorder[preorderStIdx]);

        int rootIndex = map.get(preorder[preorderStIdx]);
        int leftSubTreeLen = rootIndex - inorderStIdx;
        int rightSubTreeLen = inorderEndIdx - rootIndex;

        root.left = constructTree(preorder, inorder, map, preorderStIdx + 1,
                preorderStIdx + leftSubTreeLen, inorderStIdx, rootIndex - 1);
        root.right = constructTree(preorder, inorder, map, preorderStIdx + leftSubTreeLen + 1,
                preorderStIdx + leftSubTreeLen + rightSubTreeLen, rootIndex + 1, inorderEndIdx);

        return root;
    }

    // ---------- Helpers for main ----------
    private static void preorderOf(TreeNode node, List<Integer> out) {
        if (node == null)
            return;
        out.add(node.val);
        preorderOf(node.left, out);
        preorderOf(node.right, out);
    }

    private static void inorderOf(TreeNode node, List<Integer> out) {
        if (node == null)
            return;
        inorderOf(node.left, out);
        out.add(node.val);
        inorderOf(node.right, out);
    }

    public static void main(String[] args) {
        int[] preorder = { 3, 9, 20, 15, 7 };
        int[] inorder = { 9, 3, 15, 20, 7 };

        TreeNode root = buildTree(preorder, inorder);

        List<Integer> pre = new ArrayList<>();
        List<Integer> in = new ArrayList<>();
        preorderOf(root, pre);
        inorderOf(root, in);

        // rebuilt tree must give back the same two traversals
        System.out.println("preorder: " + pre); // Expected: [3, 9, 20, 15, 7]
        System.out.println("inorder:  " + in); // Expected: [9, 3, 15, 20, 7]
    }
}