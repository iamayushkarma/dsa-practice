package patterns.dp;

public class UglyNumberII {
    /*
     * Problem : Ugly Number II
     * LeetCode : #264
     * Link:
     * https://leetcode.com/problems/ugly-number-ii/
     * Pattern : DP + Three Pointers
     * Difficulty : Medium
     * Date Solved: 02-Jan-2027
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Build the ugly numbers in increasing order in an array.
     * - res[0] = 1.
     * - i2, i3, i5 point to the next value to multiply by
     * 2, 3 and 5.
     * - The next number is the smallest of the three products.
     * - Advance every pointer whose product equals it.
     *
     * Why It Works:
     * Every ugly number after 1 is a smaller ugly number times
     * 2, 3 or 5, so the three products cover the next one.
     * Advancing all matching pointers avoids duplicates.
     *
     * Example: n = 10
     *
     * 1, 2, 3, 4, 5, 6, 8, 9, 10, 12
     * 6 = 3*2 = 2*3, so both i2 and i3 move
     *
     * Result: 12
     *
     * Pattern Insight:
     * "nth number in a sequence built from earlier ones" is the
     * trigger. A min heap with a set also works, in
     * O(n log n).
     *
     * Mistake I Made:
     * - (Fill in from your own attempts.)
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */

    public static int nthUglyNumber(int n) {
        int[] res = new int[n];
        res[0] = 1;
        int i2 = 0, i3 = 0, i5 = 0;

        for (int i = 1; i < n; i++) {
            int nextNumber = Math.min((res[i2] * 2), Math.min((res[i3] * 3), (res[i5] * 5)));
            res[i] = nextNumber;

            if ((res[i2] * 2) == nextNumber)
                i2++;
            if ((res[i3] * 3) == nextNumber)
                i3++;
            if ((res[i5] * 5) == nextNumber)
                i5++;
        }

        return res[n - 1];
    }

    public static void main(String[] args) {
        System.out.println(nthUglyNumber(10)); // Expected: 12
        System.out.println(nthUglyNumber(1)); // Expected: 1
        System.out.println(nthUglyNumber(1690)); // Expected: 2123366400
    }
}