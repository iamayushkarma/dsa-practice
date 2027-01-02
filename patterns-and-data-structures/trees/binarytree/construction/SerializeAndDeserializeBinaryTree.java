package patterns.trees.binarytree.construction;

public class SerializeAndDeserializeBinaryTree {
    /*
     * Problem : Serialize and Deserialize Binary Tree
     * LeetCode : #297
     * Link:
     * https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
     * Pattern : Binary Tree DFS (Preorder with Null Markers)
     * Difficulty : Hard
     * Date Solved: 27-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * First tried building preorder and inorder strings, then
     * rebuilding the tree from both.
     * It failed: values can repeat, digits were read one char
     * at a time, and deserialize used fields that are empty on
     * a different object.
     *
     * Optimal Approach:
     * One preorder traversal, writing "N" for every null child
     * and a comma after every token.
     * - Split the string on commas.
     * - Read tokens in order using a shared index.
     * - "N" returns null. Otherwise create the node, then build
     * its left subtree and then its right subtree.
     *
     * Why It Works:
     * The null markers show exactly where each subtree ends, so
     * preorder alone describes one tree. index++ consumes each
     * token once, so the right subtree starts where the left
     * one finished.
     *
     * Example: root = [1,2,3,null,null,4,5]
     *
     * 1
     * / \
     * 2 3
     * / \
     * 4 5
     *
     * Result: "1,2,N,N,3,4,N,N,5,N,N,"
     *
     * Pattern Insight:
     * Rebuilding a tree needs its shape, not only its values.
     * Null markers record the shape.
     *
     * Mistake I Made:
     * - Called buildInOrder inside buildPreOrder
     * - Missed the return after appending "N"
     * - Wrote no separator between values
     * - Compared a char with a String using ==
     * - Passed a single token instead of the array in the
     * recursive calls
     *
     * Time Complexity: O(n) // serialize and deserialize
     * Space Complexity: O(n) // string, tokens, recursion
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }

    private int index;

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        encode(root, sb);
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        index = 0;
        return decode(data.split(","));
    }

    // helper functions
    private void encode(TreeNode root, StringBuilder sb) {
        if (root == null) {
            sb.append("N,");
            return;
        }
        sb.append(root.val).append(",");

        encode(root.left, sb);
        encode(root.right, sb);
    }

    private TreeNode decode(String[] token) {
        String data = token[index++];
        if (data.equals("N"))
            return null;
        TreeNode head = new TreeNode(Integer.parseInt(data));

        head.left = decode(token);
        head.right = decode(token);

        return head;
    }

    public static void main(String[] args) {
        SerializeAndDeserializeBinaryTree ser = new SerializeAndDeserializeBinaryTree();
        SerializeAndDeserializeBinaryTree deser = new SerializeAndDeserializeBinaryTree();

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(5);

        String data = ser.serialize(root);
        System.out.println(data); // Expected: 1,2,N,N,3,4,N,N,5,N,N,
        System.out.println(ser.serialize(deser.deserialize(data))); // Expected: same as above
        System.out.println(deser.deserialize(ser.serialize(null))); // Expected: null

        TreeNode neg = new TreeNode(-12);
        neg.left = new TreeNode(-12);
        System.out.println(ser.serialize(deser.deserialize(ser.serialize(neg)))); // Expected: -12,-12,N,N,N,
    }
}
