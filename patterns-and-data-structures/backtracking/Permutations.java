package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;

//TODO improve TC
public class Permutations {
    /*
     * Problem : Permutations
     * LeetCode : #46
     * Link:
     * https://leetcode.com/problems/permutations/
     * Pattern : Recursion + Backtracking (Choose from all unused)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used backtracking to build each permutation one
     * position at a time.
     * - At every level, loop over ALL elements of nums.
     * - Skip an element if it is already in curr.
     * - Otherwise add it, recurse to fill the next position,
     * then remove it (backtrack) to try the next element.
     * - When curr has n elements, add a copy to the result.
     *
     * Why It Works:
     * Each level fills one position. The first position has
     * n choices, the next has n - 1, and so on, giving all
     * n! orderings. Skipping used elements ensures each
     * number appears exactly once per permutation.
     *
     * Recursion tree for [1, 2, 3]:
     *
     * []
     * / | \
     * [1] [2] [3]
     * / \ / \ / \
     * [1,2] [1,3] [2,1] [2,3] [3,1] [3,2]
     * | | | | | |
     * [1,2,3][1,3,2][2,1,3][2,3,1][3,1,2][3,2,1]
     *
     * Pattern Insight:
     * Subsets vs Permutations:
     * - Subsets: pick / not pick, move forward with idx + 1.
     * Order doesn't matter.
     * - Permutations: loop from 0 every time and skip used
     * elements. Order matters, so [1,2] and [2,1] are
     * different.
     * Key idea:
     * - The base case is curr.size() == n, not idx == n.
     * - curr.contains() works only because nums has distinct
     * values. For duplicates (#47), use a boolean[] used
     * array plus sorting.
     * Optimization: a boolean[] used array replaces the O(n)
     * contains() check with an O(1) lookup.
     *
     * Mistake I Made:
     * - Started the loop from idx instead of 0, which
     * generated combinations, not permutations.
     * - Forgot to backtrack (remove the last element)
     * after the recursive call.
     * - Added curr directly instead of new ArrayList<>(curr).
     *
     * Time Complexity: O(n * n! * n) // n! permutations, O(n) copy each,
     * O(n) contains() check per choice
     * Space Complexity: O(n) // recursion stack + curr list
     */

    // Generate all permutations by choosing an unused element at each position.

    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        calAllPermutation(nums, res, curr);

        return res;
    }

    private static void calAllPermutation(int[] nums, List<List<Integer>> res,
            List<Integer> curr) {
        // base case: every position filled
        if (curr.size() == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            // skip elements already used
            if (curr.contains(nums[i]))
                continue;

            // choose
            curr.add(nums[i]);
            calAllPermutation(nums, res, curr);

            // backtrack
            curr.remove(curr.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3 };

        List<List<Integer>> res = permute(nums);

        System.out.println(res);
        // Expected (any order):
        // [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
    }
}
