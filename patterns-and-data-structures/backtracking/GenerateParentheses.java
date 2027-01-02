package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {
    /*-
     * Problem : Generate Parentheses
     * LeetCode : #22
     * Link:
     * https://leetcode.com/problems/generate-parentheses/
     * Pattern : Recursion + Backtracking (Constrained Choices)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Build the string one bracket at a time, tracking how
     * many '(' and ')' have been used.
     * - Add '(' if openCount < n.
     * - Add ')' if closeCount < openCount.
     * - After each recursive call, delete the last char
     *   (backtrack).
     * - When both counts reach n, add the string to result.
     *
     * Why It Works:
     * A string is valid if no prefix has more ')' than '('
     * and the totals are equal.
     * The rule closeCount < openCount keeps every prefix
     * valid, and openCount < n stops extra '('. So invalid
     * strings are never built and no final check is needed.
     * Each path makes a different sequence of choices, so
     * there are no duplicates.
     *
     * Recursion tree for n = 3:
     *
     * ""
     * └── (
     *     ├── ((
     *     │   ├── (((   -> ((()))
     *     │   └── (()
     *     │       ├── (()(   -> (()())
     *     │       └── (())   -> (())()
     *     └── ()
     *         └── ()(
     *             ├── ()((   -> ()(())
     *             └── ()()   -> ()()()
     *
     * Result: ((())), (()()), (())(), ()(()), ()()()
     *
     * Pattern Insight:
     * This is backtracking where the constraints prune the
     * tree before recursing.
     * Key idea:
     * - At most two choices at every step: '(' or ')'.
     * - No loop and no used[] array, only two counters.
     * - Counters are passed by value, so they need no undo.
     *   Only the shared StringBuilder does.
     * Compare with Permutations II (#47): that loops over
     * indices and skips used or duplicate ones, while this
     * branches on two fixed choices guarded by conditions.
     *
     * Mistake I Made:
     * - Wrote current.delete(current.length() - 1), which
     *   doesn't compile because delete() needs (start, end).
     *   Use deleteCharAt(current.length() - 1).
     *
     * Time Complexity: O(4^n / sqrt(n)) // Catalan(n) strings, each length 2n
     * Space Complexity: O(n) // recursion stack + current, excluding result
     */

    // Generate all valid combinations of n pairs of parentheses.

    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        recursiveHelper(n, 0, 0, current, result);

        return result;
    }

    private static void recursiveHelper(int n, int openCount, int closeCount,
            StringBuilder current, List<String> result) {
        // base case: all n pairs placed
        if (openCount == n && closeCount == n) {
            result.add(current.toString());
            return;
        }

        // add opening bracket if any are left
        if (openCount < n) {
            current.append('(');
            recursiveHelper(n, openCount + 1, closeCount, current, result);
            current.deleteCharAt(current.length() - 1); // backtrack
        }

        // add closing bracket only if there is an unmatched '('
        if (closeCount < openCount) {
            current.append(')');
            recursiveHelper(n, openCount, closeCount + 1, current, result);
            current.deleteCharAt(current.length() - 1); // backtrack
        }
    }

    public static void main(String[] args) {
        int n = 3;

        List<String> result = generateParenthesis(n);

        System.out.println(result);
        // Expected: [((())), (()()), (())(), ()(()), ()()()]
    }
}