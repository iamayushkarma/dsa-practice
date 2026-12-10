package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;

public class Subsets {
    /*
     * Problem : Subsets
     * LeetCode : #78
     * Link:
     * https://leetcode.com/problems/subsets/
     * Pattern : Recursion + Backtracking (Pick / Not Pick)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used recursion where each element has two choices.
     * - Start at index 0 with an empty current list.
     * - Pick: add arr[idx] to current and recurse on idx + 1.
     * - Backtrack: remove the last element to undo the pick.
     * - Not pick: recurse on idx + 1 without arr[idx].
     * - When idx reaches the end, add a copy of current
     * to the result.
     *
     * Why It Works:
     * Every element is either in a subset or not, so
     * making both choices for each element explores all
     * 2^n combinations. Each leaf of the recursion tree
     * is exactly one unique subset.
     *
     * Recursion tree for [1, 2]:
     *
     * []
     * +1 / \ skip
     * [1] []
     * +2 / \ skip +2 / \ skip
     * [1,2] [1] [2] []
     *
     * Pattern Insight:
     * This is the Pick / Not Pick pattern.
     * Key idea:
     * - At each index, branch into "include" and "exclude".
     * - Backtrack (undo the change) before trying the
     * other branch, so one shared list can be reused.
     * - The same template solves Subsets II, Combination
     * Sum, and other subsequence problems.
     *
     * Mistake I Made:
     * - Adding `current` directly instead of
     * `new ArrayList<>(current)`, so every entry in the
     * result pointed to the same (finally empty) list.
     * - Forgetting to remove the last element before the
     * not-pick call, so elements leaked into other subsets.
     * - Using remove(Integer) (by value) instead of
     * remove(int) (by index).
     *
     * Time Complexity: O(n * 2^n) // 2^n subsets, copy each in O(n)
     * Space Complexity: O(n) // recursion stack + current list
     */

    // Generate all subsets using pick / not pick recursion.

    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        calculateSubSet(nums, 0, current, result);

        return result;
    }

    private static void calculateSubSet(int[] arr, int idx, List<Integer> current,
            List<List<Integer>> result) {
        // base case: decided for every element
        if (idx == arr.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // pick
        current.add(arr[idx]);
        calculateSubSet(arr, idx + 1, current, result);

        // backtrack
        current.remove(current.size() - 1);

        // not pick
        calculateSubSet(arr, idx + 1, current, result);
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3 };

        List<List<Integer>> result = subsets(nums);

        System.out.println(result);
        // Expected (any order): [[1,2,3],[1,2],[1,3],[1],[2,3],[2],[3],[]]
    }
}