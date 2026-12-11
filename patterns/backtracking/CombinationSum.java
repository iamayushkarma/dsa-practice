package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
    /*
     * Problem : Combination Sum
     * LeetCode : #39
     * Link:
     * https://leetcode.com/problems/combination-sum/
     * Pattern : Recursion + Backtracking (Loop from start + Reuse)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used backtracking with a start index and a running sum.
     * - Start with idx = 0, sum = 0 and an empty curr list.
     * - Loop i from idx to the end of candidates.
     * - Pick candidates[i]: add it and recurse with the SAME
     * index i (so it can be reused) and sum + candidates[i].
     * - Backtrack: remove the last element.
     * - Moving to the next i in the loop is the "not pick".
     * - If sum == target, save a copy. If sum > target, stop.
     *
     * Why It Works:
     * Recursing with i (not i + 1) lets the same number be
     * picked again and again. Starting the loop from idx
     * (not 0) means the code never goes back to an earlier
     * candidate, so [2,2,3] is built but [3,2,2] never is.
     * Each combination is generated exactly once.
     *
     * Recursion tree for candidates = [2, 3], target = 5:
     *
     *                     [] sum=0
     *              +2 /            \ +3
     *          [2] sum=2          [3] sum=3
     *        +2 /     \ +3            | +3
     *   [2,2] sum=4  [2,3] sum=5 ✅  [3,3] sum=6 ✗
     *    +2 /    \ +3
     * [2,2,2]   [2,2,3]
     *  sum=6 ✗   sum=7 ✗
     *
     * Result: [2,3]
     *
     * Pattern Insight:
     * Combinations family (only move forward):
     * - Subsets / Combinations (#78, #77): recurse with i + 1,
     * each number used once.
     * - Combination Sum (#39): recurse with i, numbers reused.
     * - Permutations (#46): loop from 0, order matters.
     * Key idea:
     * - The recursive index decides reuse: i = reuse,
     * i + 1 = use once.
     * - In the loop style, the loop itself is "not pick".
     * Don't add a separate not-pick call.
     * Optimization: sort candidates, then break out of the
     * loop as soon as sum + candidates[i] > target, since
     * every later candidate is bigger.
     *
     * Mistake I Made:
     * - No stop for sum > target, so reuse recursed forever
     * (StackOverflowError).
     * - Used curr.remove(candidates[i]), which removes by
     * INDEX because candidates[i] is an int.
     * - Looped from 0 every time, which created duplicates
     * like [2,3,2] and [3,2,2].
     * - Flipped the overshoot check to sum < target, which
     * returned immediately with no results.
     * - Mixed the loop style with an extra not-pick call
     * using candidates[i + 1], which desynced sum and curr
     * and went out of bounds.
     *
     * Time Complexity: O(N^(T/M)) // N = candidates, T = target, M = smallest candidate
     * Space Complexity: O(T/M) // max recursion depth = longest combination
     */

    // Find all unique combinations that sum to target, reusing numbers.

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        calculate(candidates, 0, 0, target, curr, result);

        return result;
    }

    private static void calculate(int[] candidates, int idx, int sum, int target,
            List<Integer> curr, List<List<Integer>> result) {
        // base case: reached target, save the answer
        if (sum == target) {
            result.add(new ArrayList<>(curr));
            return;
        }

        // base case: overshot target, stop
        if (sum > target) {
            return;
        }

        for (int i = idx; i < candidates.length; i++) {
            // pick (recurse with i, so it can be reused)
            curr.add(candidates[i]);
            calculate(candidates, i, sum + candidates[i], target, curr, result);

            // backtrack
            curr.remove(curr.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] candidates = { 2, 3, 6, 7 };
        int target = 7;

        List<List<Integer>> result = combinationSum(candidates, target);

        System.out.println(result);
        // Expected (any order): [[2,2,3],[7]]
    }
}
