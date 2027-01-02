package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;

public class PalindromePartitioning {
    /*-
     * Problem : Palindrome Partitioning
     * LeetCode : #131
     * Link:
     * https://leetcode.com/problems/palindrome-partitioning/
     * Pattern : Recursion + Backtracking (Partition by Cut Position)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Cut the string from left to right, keeping only
     * palindrome pieces.
     * - startIndex marks where the next piece begins.
     * - Try every end from startIndex to the last index.
     * - If s[startIndex..end] is a palindrome, add it,
     *   recurse from end + 1, then remove it (backtrack).
     * - When startIndex reaches s.length(), add a copy of
     *   the current pieces to the result.
     *
     * Why It Works:
     * Every partition is defined by where its first piece
     * ends, followed by a partition of the rest. Looping
     * over end tries all of those choices. Non-palindrome
     * pieces are rejected before recursing, so every saved
     * partition is valid and none is repeated.
     *
     * Recursion tree for "aab":
     *
     * []
     * ├── "a"
     * │   ├── "a"
     * │   │   └── "b"   -> [a, a, b]
     * │   └── "ab"      x not a palindrome
     * ├── "aa"
     * │   └── "b"       -> [aa, b]
     * └── "aab"         x not a palindrome
     *
     * Result: [a, a, b], [aa, b]
     *
     * Pattern Insight:
     * This is the partition form of backtracking.
     * Key idea:
     * - The loop chooses where to cut, not which element
     *   to pick.
     * - Recurse from end + 1 so pieces never overlap.
     * - Check validity before choosing, to prune early.
     * Compare with Letter Combinations (#17): that has a
     * fixed depth (one level per digit), while here the
     * depth depends on how long each piece is.
     *
     * Mistake I Made:
     * -
     *
     * Time Complexity: O(n * 2^n) // up to 2^(n-1) partitions, O(n) work each
     * Space Complexity: O(n) // recursion stack + current pieces, excluding result
     */

    // Generate all ways to split s into palindromic substrings.

    public static List<List<String>> partition(String s) {
        List<List<String>> allCombinations = new ArrayList<>();
        List<String> currentCombination = new ArrayList<>();

        backtrack(s, 0, currentCombination, allCombinations);

        return allCombinations;
    }

    private static void backtrack(String s, int startIndex,
            List<String> currentCombination, List<List<String>> allCombinations) {
        // base case: whole string has been cut
        if (startIndex == s.length()) {
            allCombinations.add(new ArrayList<>(currentCombination));
            return;
        }

        for (int end = startIndex; end < s.length(); end++) {
            // only cut here if the piece is a palindrome
            if (isPalindrome(s, startIndex, end)) {
                // choose
                currentCombination.add(s.substring(startIndex, end + 1));

                backtrack(s, end + 1, currentCombination, allCombinations);

                // backtrack
                currentCombination.remove(currentCombination.size() - 1);
            }
        }
    }

    // Two pointers: compare characters from both ends.
    private static boolean isPalindrome(String s, int start, int end) {
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "aab";

        List<List<String>> result = partition(s);

        System.out.println(result);
        // Expected (any order): [[a, a, b], [aa, b]]
    }
}