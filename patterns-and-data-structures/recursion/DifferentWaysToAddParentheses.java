package patterns.recursion;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Different Ways to Add Parentheses
 * LeetCode #: 241
 * Link: https://leetcode.com/problems/different-ways-to-add-parentheses/
 * Pattern: Divide and Conquer on Operators + Memoization
 * Difficulty: Medium
 * Date Solved: 09-Dec-2026
 *
 * Revision:
 * [ ] Day 3
 * [ ] Day 7
 * [ ] Day 14
 *
 * My Approach:
 * - Define calculate(st, end) = list of all results of expression[st..end].
 * - Base cases:
 * - Single digit (st == end): return that digit.
 * - Two-digit number (end - st == 1 and expression[st] is a digit):
 * parse the substring and return it.
 * - Otherwise, try every operator at index i in st..end as the LAST
 * operation to be evaluated:
 * - Left part = calculate(st, i - 1)
 * - Right part = calculate(i + 1, end)
 * - Combine every left value with every right value using the operator
 * and add each result to res.
 * - Memoize the result list in dp[st][end] so the same substring is not
 * solved again.
 * - Return the list for the whole expression: calculate(0, n - 1).
 *
 * Why It Works:
 * - Every way of placing parentheses has exactly one operator evaluated
 * last (the root of the expression tree). Trying every operator as that
 * root covers all groupings.
 * - Left and right subexpressions are independent, so the results for the
 * whole are the cross product of left results and right results.
 * - Duplicates are kept on purpose, since each grouping counts separately.
 * - Different splits can lead to the same substring (for example "3-4*5"
 * appears inside several larger splits), so dp[st][end] avoids
 * recomputing it.
 *
 * Pattern Insight:
 * - "All ways to parenthesize / split / evaluate" is divide and conquer:
 * pick the split point, solve left and right, combine with a cross product.
 * - Same shape as Unique Binary Search Trees II (95) and Burst Balloons (312).
 * - Memoize on (start, end) when the same subrange repeats.
 * - The number of results grows like the Catalan numbers, so the output
 * itself can be large even with memoization.
 *
 * Mistake I Made:
 * - Easy to forget the two-digit base case. Numbers go up to 99, so a
 * substring like "11" has no operator and must be parsed, not split.
 * - Check dp[st][end] before building res, and store the list only after
 * the loop ends. Base cases are not memoized, which is fine because
 * they are O(1).
 * - Loop skips digits with continue so only operators are treated as
 * split points.
 *
 * Time Complexity:
 * - Number of distinct subranges is O(n^2), but each stores a list whose
 * size can reach a Catalan number C(k), where k is the operator count.
 * - Overall roughly O(n^2 * C(k)) for combining, bounded by the output size.
 * - n <= 20, so at most about 10 operators, which is fine.
 *
 * Space Complexity:
 * - O(n^2) for the dp table of references.
 * - Plus the stored result lists, which are O(C(k)) per entry.
 * - Recursion depth is at most O(n).
 */

class DifferentWaysToAddParentheses {

    public List<Integer> diffWaysToCompute(String expression) {
        int n = expression.length();
        List<Integer>[][] dp = new ArrayList[n][n];
        return calculate(expression, 0, n - 1, dp);
    }

    public List<Integer> calculate(String expression, int st, int end, List<Integer>[][] dp) {
        List<Integer> res = new ArrayList<>();

        if (dp[st][end] != null)
            return dp[st][end];

        // base case for single digit
        if (st == end) {
            char ch = expression.charAt(st);
            res.add(ch - '0');
            return res;
        }

        // base case for double digit
        if (end - st == 1 && Character.isDigit(expression.charAt(st))) {
            int ch = Integer.parseInt(expression.substring(st, end + 1));
            res.add(ch);
            return res;
        }

        for (int i = st; i <= end; i++) {
            if (Character.isDigit(expression.charAt(i)))
                continue;

            char operator = expression.charAt(i);

            List<Integer> l1 = calculate(expression, st, i - 1, dp);
            List<Integer> r1 = calculate(expression, i + 1, end, dp);

            for (int l : l1) {
                for (int r : r1) {
                    if (operator == '*') {
                        res.add(l * r);
                    } else if (operator == '-') {
                        res.add(l - r);
                    } else {
                        res.add(l + r);
                    }
                }
            }
        }
        dp[st][end] = res;

        return res;
    }
}