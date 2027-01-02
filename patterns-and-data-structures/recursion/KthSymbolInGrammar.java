package patterns.recursion;

/**
 * Problem: K-th Symbol in Grammar
 * LeetCode #: 779
 * Link: https://leetcode.com/problems/k-th-symbol-in-grammar/
 * Pattern: Recursion on Binary Tree Structure (Parent-Child Mapping)
 * Difficulty: Medium
 * Date Solved: 09-Dec-2026
 *
 * Revision:
 * [ ] Day 3
 * [ ] Day 7
 * [ ] Day 14
 *
 * My Approach:
 * - Do not build the rows. Row n has 2^(n-1) symbols, which is too large
 *   for n = 30.
 * - Treat the rows as a binary tree: every symbol in row n-1 produces two
 *   children in row n (0 -> 01, 1 -> 10).
 * - The k-th symbol in row n has its parent at position (k + 1) / 2
 *   in row n-1.
 * - If k is odd, it is the left child, so it equals the parent's value.
 * - If k is even, it is the right child, so it is the flip of the parent
 *   (1 - parent).
 * - Base case: n == 1 returns 0.
 *
 * Why It Works:
 * - Each parent expands into exactly two children, left then right, so
 *   positions 2p-1 and 2p in row n both come from position p in row n-1.
 *   That gives parent = (k + 1) / 2.
 * - 0 -> 01 means left = 0 (same), right = 1 (flipped).
 *   1 -> 10 means left = 1 (same), right = 0 (flipped).
 *   So left is always the same as the parent and right is always the flip.
 * - Going up one row at a time reaches row 1, whose only symbol is 0.
 *
 * Pattern Insight:
 * - When a problem builds a huge sequence by a fixed expansion rule,
 *   find the parent of the position you want instead of building the sequence.
 * - Recursion goes up from (n, k) to (1, 1), then the answer is rebuilt
 *   on the way back using same / flip.
 * - Alternative O(1) answer: Integer.bitCount(k - 1) % 2.
 *   The number of flips from the root equals the number of 1-bits in k - 1.
 *
 * Mistake I Made:
 * - Built the string row by row, but overwrote str inside the for loop
 *   while iterating over it, so the row never grew beyond length 2.
 *   The next row should be built in a separate StringBuilder.
 * - Even with that fixed, building rows is O(2^n) in time and memory
 *   and fails for n = 30.
 *
 * Time Complexity:
 * - O(n), one recursive call per row.
 *
 * Space Complexity:
 * - O(n) for the recursion stack (at most 30 frames).
 * - Can be O(1) with the bitCount approach.
 */

class KthSymbolInGrammar {

    public int kthGrammar(int n, int k) {
        if (n == 1)
            return 0;

        int parent = kthGrammar(n - 1, (k + 1) / 2);

        if (k % 2 == 1)
            return parent;
        return 1 - parent;
    }
}
