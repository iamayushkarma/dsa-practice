package patterns.recursion;

import java.util.Arrays;

public class HIndex {
    /*
     * Problem : H-Index
     * LeetCode : #274
     * Link:
     * https://leetcode.com/problems/h-index/
     * Pattern : Counting Sort / Bucket Sort
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used a count array (bucket sort) of size n + 1.
     * - For each paper, increment count[min(citations, n)].
     * Any citation count above n is capped at n.
     * - Walk the count array from h = n down to 0,
     * keeping a running total of papers.
     * - The running total at index h is the number of
     * papers with at least h citations.
     * - Return the first h where papers >= h.
     *
     * Why It Works:
     * h can never exceed n, since you can't have more
     * than n papers. So a paper with 100 citations is
     * worth the same as one with n citations, which lets
     * the array stay at size n + 1.
     * Walking from high to low means the first h that
     * satisfies papers >= h is the largest valid h.
     *
     * Pattern Insight:
     * This is a Counting / Bucket Sort problem.
     * Key idea:
     * - When the answer is bounded by n, cap the values
     * at n and bucket them instead of sorting.
     * - Use a suffix sum (running total from the right)
     * to answer "how many are at least h?" in O(1).
     * Progression: Brute force O(n^2) -> Sort O(n log n)
     * -> Count array O(n).
     *
     * Mistake I Made:
     * - Started with brute force: counted papers for
     * every h from 0 to n, which is O(n^2).
     * - Forgot that h is capped at n, so a huge citation
     * count can't push h beyond the number of papers.
     * - Kept redundant variables (h and i always equal,
     * an unused `paper` variable).
     * - Got the expected value of a large test case
     * wrong (834 instead of 833).
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) // count array
     */

    // Find the h-index using a count array (bucket sort).

    public static int hIndex(int[] citations) {
        int n = citations.length;
        int[] count = new int[n + 1];

        for (int c : citations) {
            count[Math.min(c, n)]++;
        }

        int papers = 0;
        for (int h = n; h >= 0; h--) {
            papers += count[h];
            if (papers >= h) {
                return h;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int[] citations = { 3, 0, 6, 1, 5 };

        int result = hIndex(citations);

        System.out.println(Arrays.toString(citations) + " -> " + result);
        // Expected: 3
    }
}
