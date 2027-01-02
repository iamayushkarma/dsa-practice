package patterns.recursion;

public class CountGoodNumbers {
    /*
     * Problem : Count Good Numbers
     * LeetCode : #1922
     * Link:
     * https://leetcode.com/problems/count-good-numbers/
     * Pattern : Recursion / Binary Exponentiation
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used Combinatorics + Binary Exponentiation.
     * - Even indices (0, 2, 4...) can hold 0, 2, 4, 6, 8 (5 choices).
     * - Odd indices (1, 3, 5...) can hold 2, 3, 5, 7 (4 choices).
     * - Count of even indices = (n + 1) / 2.
     * - Count of odd indices = n / 2.
     * - Answer = 5^evenIdx * 4^oddIdx (mod 1e9+7).
     * - Calculate powers recursively by halving the exponent.
     *
     * Why It Works:
     * Each position is chosen independently, so the
     * total count is the product of the choices at
     * every position.
     *
     * For power:
     * - If p is even: num^p = half * half
     * - If p is odd : num^p = half * half * num
     * where half = num^(p/2).
     *
     * Example:
     * n = 4
     * evenIdx = 2, oddIdx = 2
     *
     * 5² × 4² = 25 × 16 = 400
     *
     * Pattern Insight:
     * Binary Exponentiation is a Divide & Conquer pattern.
     * Key idea:
     * - Solve for p/2 only once and reuse the result.
     * - Apply mod after every multiplication.
     * - When n is huge (up to 10^15), O(n) is not
     * possible, so think O(log n).
     *
     * Mistakes To Avoid:
     * - Using int for n or the exponent causes overflow.
     * - Forgetting mod after each multiplication.
     * - Calling power(num, p/2) twice, which makes it O(p).
     * - Swapping the counts: index 0 is even, so even
     * positions get the extra one when n is odd.
     *
     * Time Complexity: O(log n)
     * Space Complexity: O(log n) (recursion stack)
     */

    private static final long MOD = 1_000_000_007;

    // Count good digit strings of length n.

    public static int countGoodNumbers(long n) {
        long evenIdx = (n + 1) / 2;
        long oddIdx = n / 2;

        long res = (power(5, evenIdx) * power(4, oddIdx)) % MOD;

        return (int) res;
    }

    // Calculate (num ^ p) % MOD.

    private static long power(int num, long p) {
        if (p == 0)
            return 1;

        long half = power(num, p / 2);
        long res = (half * half) % MOD;

        return (p % 2 == 0) ? res : (res * num) % MOD;
    }

    public static void main(String[] args) {
        long n = 50;

        System.out.println(countGoodNumbers(n)); // 564908303
    }
}