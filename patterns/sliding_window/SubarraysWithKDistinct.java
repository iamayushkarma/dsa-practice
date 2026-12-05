package patterns.sliding_window;

import java.util.HashMap;

public class SubarraysWithKDistinct {

    /*
     * Problem: Subarrays with K Different Integers
     * LeetCode Number: 992
     * Link: https://leetcode.com/problems/subarrays-with-k-different-integers/
     * Pattern: Sliding Window + At Most K Distinct
     * Difficulty: Hard
     * Date Solved: 05-Dec-2026
     * Revision: [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Count subarrays with exactly K distinct integers by subtracting:
     * atMostK(nums, k) - atMostK(nums, k - 1).
     *
     * The atMostK method uses a sliding window and a HashMap to track
     * the frequency of each integer. Expand the window by moving we.
     * If the window contains more than k distinct integers, shrink it
     * from the left by moving ws until the condition is satisfied.
     *
     * For each right endpoint, we - ws + 1 gives the number of valid
     * subarrays ending at that endpoint.
     *
     * Optimal Approach:
     * Use the same sliding-window method to count subarrays with at most
     * K distinct integers, then subtract the count for at most K - 1.
     *
     * Pattern Insight:
     * Exactly K = At Most K - At Most (K - 1).
     * A sliding window can efficiently count subarrays satisfying an
     * "at most K" constraint because all shorter windows ending at the
     * same right endpoint are also valid.
     *
     * Mistake I Made:
     * No specific mistake recorded.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(k) for the frequency map, bounded by O(n)
     */

    public int subarraysWithKDistinct(int[] nums, int k) {
        if (k < 0)
            return 0;
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }

    public int atMostK(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int res = 0;
        int n = nums.length;
        int ws = 0, we = 0;

        while (we < n) {
            // Expansion phase
            int num = nums[we];
            map.put(num, map.getOrDefault(num, 0) + 1);

            // Shrinking
            while (map.size() > k) {
                int leftNum = nums[ws];
                map.put(leftNum, map.get(leftNum) - 1);

                if (map.get(leftNum) == 0) {
                    map.remove(leftNum);
                }

                ws++;
            }

            res += we - ws + 1;
            we++;
        }

        return res;
    }

    public static void main(String[] args) {
        SubarraysWithKDistinct solution = new SubarraysWithKDistinct();

        assert solution.subarraysWithKDistinct(
                new int[] { 1, 2, 1, 2, 3 }, 2) == 7;

        assert solution.subarraysWithKDistinct(
                new int[] { 1, 2, 1, 3, 4 }, 3) == 3;

        assert solution.subarraysWithKDistinct(
                new int[] { 1, 2, 1, 2, 3 }, 1) == 5;

        System.out.println("All test cases passed.");
    }
}