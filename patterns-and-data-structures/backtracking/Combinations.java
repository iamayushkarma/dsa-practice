package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;

public class Combinations {
    /*
     * Problem : Combinations
     * LeetCode : #77
     * Link:
     * https://leetcode.com/problems/combinations/
     * Pattern : Recursion + Backtracking (Pick / Not Pick + Pruning)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used pick / not pick recursion over the numbers 1..n.
     * - Start at num = 1 with an empty curr list.
     * - Pick: add num and recurse on num + 1.
     * - Backtrack: remove the last element.
     * - Not pick: recurse on num + 1 without num.
     * - When curr has k numbers, save a copy and return.
     * - Prune: if the numbers left (n - num + 1) are fewer
     * than the numbers still needed (k - curr.size()),
     * return early.
     *
     * Why It Works:
     * Moving only forward (num + 1) means numbers are always
     * picked in increasing order, so [1,2] is built but
     * [2,1] never is. Each combination is generated exactly
     * once, with no used array needed.
     * Pruning cuts branches that can never reach k numbers,
     * so the work drops from about 2^n paths to close to
     * C(n, k).
     *
     * Recursion tree for n = 3, k = 2:
     *
     *                       [] num=1
     *               +1 /              \ skip 1
     *             [1] num=2           [] num=2
     *          +2 /     \ skip 2    +2 /    \ skip 2
     *      [1,2] ✅   [1] num=3   [2] num=3   [] num=3
     *                  +3 |         +3 |       ✂ pruned
     *                  [1,3] ✅     [2,3] ✅   (1 left, need 2)
     *
     * Result: [1,2], [1,3], [2,3]
     *
     * Pattern Insight:
     * Combinations = Subsets with a fixed size k.
     * Key idea:
     * - Order doesn't matter, so only move forward
     * (num + 1). Never loop from the start like in
     * Permutations.
     * - Two base cases: size == k (save) and not enough
     * numbers left (return without saving).
     * - Check size == k FIRST, or a full answer reached at
     * the end (e.g. [1,2] with num = 3) gets lost.
     * - Pruning rule: numbers left < numbers needed → stop.
     *
     * Mistake I Made:
     * - Used the Permutations template (loop from 0 + used
     * array), which generated both [1,2] and [2,1].
     * - Hardcoded the array size as 4 from the example
     * instead of using n.
     * - Indexed the used array with i % k, so different
     * numbers shared the same flag.
     * - Wrote only the pick branch, so just one combination
     * was produced.
     * - Not pick went backward (num - 1), causing infinite
     * recursion and StackOverflowError.
     * - Stop condition compared num == k instead of num > n,
     * and saved incomplete answers there.
     * - No pruning, so dead branches made it slow.
     *
     * Time Complexity: O(k * C(n, k)) // with pruning; copy each answer in O(k)
     * Space Complexity: O(k) // recursion depth bounded by n, curr up to k
     */

    // Generate all combinations of k numbers from 1..n using pick / not pick.

    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        calculate(n, k, 1, curr, result);

        return result;
    }

    private static void calculate(int n, int k, int num, List<Integer> curr,
            List<List<Integer>> result) {
        // base case: picked k numbers, save the answer
        if (curr.size() == k) {
            result.add(new ArrayList<>(curr));
            return;
        }

        // prune: not enough numbers left to reach k
        // (also covers num > n, where 0 numbers are left)
        if (n - num + 1 < k - curr.size())
            return;

        // pick
        curr.add(num);
        calculate(n, k, num + 1, curr, result);

        // backtrack
        curr.remove(curr.size() - 1);

        // not pick
        calculate(n, k, num + 1, curr, result);
    }

    public static void main(String[] args) {
        int n = 4, k = 2;

        List<List<Integer>> result = combine(n, k);

        System.out.println(result);
        // Expected (any order): [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
    }
}
