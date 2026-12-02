package patterns.two_pointers;

import java.util.Arrays;

public class NumberOfSubsequences {

    /**
     * Problem: Number of Subsequences That Satisfy the Given Sum Condition
     * LeetCode Number: 1498
     * Link:
     * https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/
     * Pattern: Sorting + Two Pointers + Modular Arithmetic
     * Difficulty: Medium
     * Date Solved: 25-Nov-2026
     *
     * Revision: [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * 1. Sort the array.
     * 2. Use two pointers: l at the beginning and r at the end.
     * 3. If nums[l] + nums[r] <= target:
     * - All combinations of elements between l and r
     * can form valid subsequences with nums[l].
     * - Add 2^(r-l) to the count.
     * - Move l forward.
     * 4. Otherwise, move r backward.
     * 5. Use precomputed powers of 2 with modulo to avoid overflow.
     *
     * Optimal Approach:
     * Sorting + Two Pointers + Precomputed Powers of 2.
     *
     * Pattern Insight:
     * When the smallest and largest elements satisfy the condition,
     * every combination of elements between them is also valid.
     * Therefore, the number of valid combinations is 2^(r-l).
     *
     * Mistake I Made:
     * 1. Used Math.pow(), which returns double.
     * 2. Used int for count, causing integer overflow.
     * 3. Applied modulo only at the end instead of during accumulation.
     *
     * Time Complexity: O(n log n) - Sorting dominates.
     * Space Complexity: O(n) - Precomputed powers array.
     */

    private static final int MOD = 1_000_000_007;

    public static int numSubseq(int[] nums, int target) {
        Arrays.sort(nums);

        int n = nums.length;
        int l = 0, r = n - 1;
        long count = 0;

        int[] pow = new int[n];
        pow[0] = 1;

        for (int i = 1; i < n; i++) {
            pow[i] = (int) (2L * pow[i - 1] % MOD);
        }

        while (l <= r) {
            if ((long) nums[l] + nums[r] <= target) {
                count = (count + pow[r - l]) % MOD;
                l++;
            } else {
                r--;
            }
        }

        return (int) count;
    }

    public static void main(String[] args) {
        assert numSubseq(new int[] { 3, 5, 6, 7 }, 9) == 4;
        assert numSubseq(new int[] { 3, 3, 6, 8 }, 10) == 6;
        assert numSubseq(new int[] { 2, 3, 3, 4, 6, 7 }, 12) == 61;
        assert numSubseq(new int[] { 5 }, 5) == 0;
        assert numSubseq(new int[] { 3 }, 6) == 1;

        System.out.println("All test cases passed!");
    }
}