package patterns.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PermutationsII {
    /*
     * Problem : Permutations II
     * LeetCode : #47
     * Link:
     * https://leetcode.com/problems/permutations-ii/
     * Pattern : Recursion + Backtracking (Used array + Skip Duplicates)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Same backtracking as Permutations (#46), with a
     * boolean[] used array and a duplicate-skip rule.
     * - Sort nums so equal values sit next to each other.
     * - At every level, loop over all indices from 0.
     * - Skip index i if it's already used in curr.
     * - Skip index i if nums[i] == nums[i-1] and copy i-1
     * is NOT used.
     * - Otherwise choose it, mark it used, recurse, then
     * backtrack (remove it and unmark it).
     * - When curr has n elements, add a copy to the result.
     *
     * Why It Works:
     * contains() can't be used here, because the same value
     * can appear twice in a valid permutation. Tracking by
     * INDEX with boolean[] solves that.
     * Duplicates come from swapping identical copies:
     * [1a,1b,2] and [1b,1a,2] are the same permutation.
     * The rule "use copy i only if copy i-1 is already used"
     * forces identical values to always be picked in their
     * sorted order (1a before 1b), so each arrangement is
     * built exactly once.
     *
     * Recursion tree for [1, 1, 2] (1a, 1b, 2):
     *
     * []
     * / x \
     * [1a] (1b skipped: [2]
     * / \ 1a unused) / x
     * [1a,1b] [1a,2] [2,1a] (1b skipped)
     * | | |
     * [1,1,2] [1,2,1] [2,1,1]
     *
     * Result: [1,1,2], [1,2,1], [2,1,1]
     *
     * Pattern Insight:
     * This is Permutations + Skip Duplicates.
     * Key idea:
     * - Sort first so duplicates are adjacent.
     * - Track used positions by index (boolean[]), not by
     * value, because values repeat.
     * - Skip rule: i > 0 && nums[i] == nums[i-1] && !used[i-1].
     * Compare with Subsets II (#90): both sort and skip
     * duplicates, but subsets skip in the not-pick branch,
     * while permutations skip at the same level of the loop.
     *
     * Mistake I Made:
     * - Tried curr.contains(nums[i]), which blocks valid
     * permutations like [1,1,2] because the value repeats.
     * - Forgot to sort, so nums[i] == nums[i-1] missed
     * duplicates that weren't adjacent.
     * - Forgot to reset bool[i] = false when backtracking.
     *
     * Time Complexity: O(n * n!) // up to n! permutations, O(n) copy each
     * Space Complexity: O(n) // recursion stack + curr + used array
     */

    // Generate all unique permutations using a used array and skipping duplicates.

    public static List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean[] bool = new boolean[nums.length];

        calAllPermutation(nums, res, curr, bool);

        return res;
    }

    private static void calAllPermutation(int[] nums, List<List<Integer>> res,
            List<Integer> curr, boolean[] bool) {
        // base case: every position filled
        if (curr.size() == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            // skip index already used in this permutation
            if (bool[i])
                continue;

            // skip duplicate: same value as previous copy,
            // and the previous copy isn't used yet
            if (i > 0 && nums[i] == nums[i - 1] && !bool[i - 1])
                continue;

            // choose
            curr.add(nums[i]);
            bool[i] = true;

            calAllPermutation(nums, res, curr, bool);

            // backtrack
            curr.remove(curr.size() - 1);
            bool[i] = false;
        }
    }

    public static void main(String[] args) {
        int[] nums = { 1, 1, 2 };

        List<List<Integer>> res = permuteUnique(nums);

        System.out.println(res);
        // Expected (any order): [[1,1,2],[1,2,1],[2,1,1]]
    }
}
