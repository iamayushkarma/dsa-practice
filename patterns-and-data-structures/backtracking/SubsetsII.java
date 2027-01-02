package patterns.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsetsII {
    /*
     * Problem : Subsets II
     * LeetCode : #90
     * Link:
     * https://leetcode.com/problems/subsets-ii/
     * Pattern : Recursion + Backtracking (Pick / Not Pick + Skip Duplicates)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Same pick / not pick recursion as Subsets (#78),
     * with two changes to handle duplicates.
     * - Sort the array so equal values sit next to each other.
     * - Pick: add arr[idx] and recurse on idx + 1.
     * - Backtrack: remove the last element.
     * - Not pick: skip ALL copies of arr[idx], then recurse
     * on the first different value.
     * - When idx reaches the end, add a copy of current
     * to the result.
     *
     * Why It Works:
     * Duplicate subsets come from the not-pick branch.
     * If I choose not to take a 2, taking the next 2 through
     * another path builds a subset that already exists.
     * Skipping every copy on not pick means each count of
     * a value (zero 2s, one 2, two 2s, ...) is built
     * exactly once, by the pick branch.
     *
     * Recursion tree for [1, 2, 2]:
     *
     * []
     * +1 / \ skip 1
     * [1] []
     * +2 / \ skip 2s +2 / \ skip 2s
     * [1,2] [1] [2] []
     * +2 / \ end +2 / \ end
     * [1,2,2] [1,2] [2,2] [2]
     *
     * Result: [1,2,2], [1,2], [1], [2,2], [2], []
     *
     * Pattern Insight:
     * This is Pick / Not Pick + Skip Duplicates.
     * Key idea:
     * - Sort first so duplicates are adjacent.
     * - Pick normally, but when not picking a value,
     * jump past all its copies.
     * - The same trick handles Combination Sum II and
     * Permutations II.
     * - Difference from #78: only Arrays.sort and the
     * while loop are new.
     *
     * Mistake I Made:
     * - Used an extra `dp` list to track used values. It was
     * shared across all branches and never backtracked, so
     * once a value was used it was blocked everywhere.
     * - Wrapped the pick in an if, but the remove always ran,
     * which deleted the wrong element or crashed on an
     * empty list.
     * - Forgot to sort, so duplicates weren't adjacent.
     *
     * Time Complexity: O(n * 2^n) // sort + up to 2^n subsets, copy each in O(n)
     * Space Complexity: O(n) // recursion stack + current list
     */

    // Generate all unique subsets using pick / not pick and skipping duplicates.

    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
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

        // skip duplicates: move idx to the last copy of arr[idx]
        while ((idx + 1) < arr.length && arr[idx] == arr[idx + 1])
            idx++;

        // not pick
        calculateSubSet(arr, idx + 1, current, result);
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 2 };

        List<List<Integer>> result = subsetsWithDup(nums);

        System.out.println(result);
        // Expected (any order): [[1,2,2],[1,2],[1],[2,2],[2],[]]
    }
}
