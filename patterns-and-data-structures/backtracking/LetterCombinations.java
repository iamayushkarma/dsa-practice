package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class LetterCombinations {
    /*-
     * Problem : Letter Combinations of a Phone Number
     * LeetCode : #17
     * Link:
     * https://leetcode.com/problems/letter-combinations-of-a-phone-number/
     * Pattern : Recursion + Backtracking (One Level per Digit)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Pick one letter for each digit, moving left to right.
     * - Store the digit -> letters mapping in a Map.
     * - index tells which digit is being filled.
     * - Loop over that digit's letters.
     * - Append a letter, recurse with index + 1, then
     *   delete it (backtrack).
     * - When index reaches digits.length(), add the string
     *   to the result.
     *
     * Why It Works:
     * Each level of recursion handles exactly one digit and
     * tries all of its letters, so every combination is
     * built. Each path picks a different sequence of
     * letters, so there are no duplicates.
     *
     * Recursion tree for "23":
     *
     * ""
     * ├── a
     * │   ├── ad
     * │   ├── ae
     * │   └── af
     * ├── b
     * │   ├── bd
     * │   ├── be
     * │   └── bf
     * └── c
     *     ├── cd
     *     ├── ce
     *     └── cf
     *
     * Result: ad, ae, af, bd, be, bf, cd, ce, cf
     *
     * Pattern Insight:
     * This is a Cartesian product built with backtracking.
     * Key idea:
     * - Depth of the tree = number of digits.
     * - Branches at each level = letters on that digit.
     * - No used[] array and no skip rule, because each
     *   level has its own set of choices.
     * Compare with Generate Parentheses (#22): that has
     * conditions to prune choices, while here every choice
     * is valid.
     *
     * Mistake I Made:
     * -
     *
     * Time Complexity: O(n * 4^n) // up to 4^n strings, each of length n
     * Space Complexity: O(n) // recursion stack + current, excluding result
     */

    private static final Map<Character, String> KEYPAD = Map.of(
            '2', "abc",
            '3', "def",
            '4', "ghi",
            '5', "jkl",
            '6', "mno",
            '7', "pqrs",
            '8', "tuv",
            '9', "wxyz");

    // Generate all letter combinations for the given digits.

    public static List<String> letterCombinations(String digits) {
        List<String> possibleCombinations = new ArrayList<>();

        // no digits means no combinations, not [""]
        if (digits.isEmpty()) {
            return possibleCombinations;
        }

        StringBuilder currentCombination = new StringBuilder();

        backtrack(digits, 0, currentCombination, possibleCombinations);

        return possibleCombinations;
    }

    private static void backtrack(String digits, int index,
            StringBuilder currentCombination, List<String> possibleCombinations) {
        // base case: one letter chosen for every digit
        if (index == digits.length()) {
            possibleCombinations.add(currentCombination.toString());
            return;
        }

        String letters = KEYPAD.get(digits.charAt(index));

        for (int i = 0; i < letters.length(); i++) {
            // choose
            currentCombination.append(letters.charAt(i));

            backtrack(digits, index + 1, currentCombination, possibleCombinations);

            // backtrack
            currentCombination.deleteCharAt(currentCombination.length() - 1);
        }
    }

    public static void main(String[] args) {
        String digits = "23";

        List<String> result = letterCombinations(digits);

        System.out.println(result);
        // Expected (any order): [ad, ae, af, bd, be, bf, cd, ce, cf]
    }
}