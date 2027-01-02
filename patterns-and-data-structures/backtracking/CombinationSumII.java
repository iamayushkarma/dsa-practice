package patterns.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSumII {
    /*
     * Problem : Combination Sum II
     * LeetCode : #40
     * Link:
     * https://leetcode.com/problems/combination-sum-ii/
     * Pattern : Recursion + Backtracking (Loop from start + Skip Duplicates)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Same loop-style backtracking as Combination Sum (#39),
     * with three changes.
     * - Sort candidates so duplicates are adjacent.
     * - Loop i from idx to the end.
     * - Skip candidates[i] if it equals candidates[i - 1] AND
     * i > idx (a repeated choice at the same level).
     * - Pick candidates[i] and recurse with i + 1, so each
     * element is used at most once.
     * - Backtrack: remove the last element.
     * - If sum == target, save a copy. If sum > target, stop.
     * - Since the array is sorted, break as soon as
     * sum + candidates[i] > target.
     *
     * Why It Works:
     * Each loop level decides ONE position in the combination.
     * Trying the same value twice at the same position builds
     * the same combinations twice, so only the first copy of
     * each value is tried per level (i > idx check).
     * A duplicate can still be used at a DEEPER level, which
     * is why [1,1,6] is still found.
     * Recursing with i + 1 makes sure each element is used
     * only once.
     *
     * Recursion tree for candidates = [1, 1, 2], target = 3:
     * (1a and 1b are the two copies of 1)
     *
     *                      [] sum=0, idx=0
     *          +1a /           x 1b            \ +2
     *       [1] sum=1      (same level as   [2] sum=2
     *       idx=1           1a, skipped)     idx=3, no options
     *    +1b /      \ +2
     *  [1,1] sum=2  [1,2] sum=3 ✅
     *  idx=2
     *     | +2
     *  [1,1,2] sum=4 ✗ (break)
     *
     * Result: [1,2] (built once, not twice)
     *
     * Pattern Insight:
     * Combinations family:
     * - #39: recurse with i (reuse allowed), no duplicates in input.
     * - #40: recurse with i + 1 (use once), duplicates in input.
     * Key idea:
     * - i = reuse, i + 1 = use once.
     * - Skip rule: i > idx && candidates[i] == candidates[i - 1].
     * i > idx (NOT i > 0) means "skip only at the same level".
     * - Same duplicate-skip idea as Subsets II (#90) and
     * Permutations II (#47): sort first, then skip repeats.
     * - Sorting also allows an early break once the sum
     * would exceed target.
     *
     * Mistake I Made:
     * - Wrote curr.add(curr.size() - 1) instead of
     * curr.remove(...), which added junk values instead of
     * backtracking.
     * - Recursed with i (copied from #39), which reused
     * elements.
     * - Used i > 0 in the skip rule, which also blocked valid
     * duplicates at deeper levels, so [1,1,6] was never found.
     *
     * Time Complexity: O(2^n * n) // worst case: every subset, copy each in O(n)
     * Space Complexity: O(n) // recursion depth + curr list
     */

    // Find all unique combinations summing to target, using each element once.

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        calculate(candidates, target, 0, 0, curr, result);

        return result;
    }

    private static void calculate(int[] candidates, int target, int idx, int sum,
            List<Integer> curr, List<List<Integer>> result) {
        // base case: reached target, save the answer
        if (sum == target) {
            result.add(new ArrayList<>(curr));
            return;
        }

        // base case: overshot target, stop
        if (sum > target)
            return;

        for (int i = idx; i < candidates.length; i++) {
            // skip duplicate at the same level
            if (i > idx && candidates[i] == candidates[i - 1])
                continue;

            // sorted: every later candidate is bigger, so stop
            if (sum + candidates[i] > target)
                break;

            // pick (recurse with i + 1, so each element is used once)
            curr.add(candidates[i]);
            calculate(candidates, target, i + 1, sum + candidates[i], curr, result);

            // backtrack
            curr.remove(curr.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] candidates = { 10, 1, 2, 7, 6, 1, 5 };
        int target = 8;

        List<List<Integer>> result = combinationSum2(candidates, target);

        System.out.println(result);
        // Expected (any order): [[1,1,6],[1,2,5],[1,7],[2,6]]
    }
}
