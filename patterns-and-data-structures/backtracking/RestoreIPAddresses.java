package patterns.backtracking;

import java.util.ArrayList;
import java.util.List;

public class RestoreIPAddresses {
    /*-
     * Problem : Restore IP Addresses
     * LeetCode : #93
     * Link:
     * https://leetcode.com/problems/restore-ip-addresses/
     * Pattern : Recursion + Backtracking (Partition by Cut Position)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Cut the string into exactly 4 valid parts.
     * - index marks where the next part begins, parts counts
     *   how many are already chosen.
     * - Try lengths 1 to 3 for the next part.
     * - Stop on a leading zero or a value above 255.
     * - Append part + '.', recurse, then restore the old
     *   length of sb (backtrack).
     * - At 4 parts, save only if the whole string is used.
     *
     * Why It Works:
     * Every IP address is defined by where each part ends,
     * and the loop tries every allowed end. Invalid parts
     * are never added. If one part has a leading zero or is
     * above 255, any longer part is invalid too, so break is
     * safe.
     *
     * Recursion tree for "25525511135" (dead branches
     * trimmed):
     *
     * ""
     * ├── 2             x
     * ├── 25            x
     * └── 255
     *     ├── 2         x
     *     ├── 25        x
     *     └── 255
     *         ├── 1     x chars left over
     *         ├── 11
     *         │   └── 135  -> 255.255.11.135
     *         └── 111
     *             └── 35   -> 255.255.111.35
     *
     * Result: 255.255.11.135, 255.255.111.35
     *
     * Pattern Insight:
     * This is partition backtracking with a fixed number of
     * pieces.
     * Key idea:
     * - The loop chooses where to cut.
     * - Depth is at most 4, branches at most 3.
     * - parts is passed by value, so only sb needs undo.
     * Compare with Palindrome Partitioning (#131): same cut
     * style, but here the piece count and length are limited.
     *
     * Mistake I Made:
     * - Recursed with i instead of i + 1 (infinite recursion).
     * - Appended only s.charAt(i), not the whole part.
     * - Swapped the substring arguments in the range check,
     *   and used 256 instead of 255.
     * - Removed only the '.' when backtracking. Save the
     *   length and use setLength().
     * - Did not check parts == 4 in the base case.
     * - Added an extra backtrack call with parts - 1.
     *
     * Time Complexity: O(1) // at most 3^4 paths, valid input length <= 12
     * Space Complexity: O(1) // depth <= 4, excluding result
     */

    // Generate all valid IP addresses from the digit string.

    public static List<String> restoreIpAddresses(String s) {
        List<String> combinations = new ArrayList<>();

        backtrack(s, 0, 0, new StringBuilder(), combinations);

        return combinations;
    }

    private static void backtrack(String s, int index, int parts,
            StringBuilder sb, List<String> combinations) {
        // base case: 4 parts chosen
        if (parts == 4) {
            if (index == s.length()) {
                // drop the trailing dot
                combinations.add(sb.substring(0, sb.length() - 1));
            }
            return;
        }

        for (int i = index; i < s.length() && i < index + 3; i++) {
            // no leading zeros
            if (i > index && s.charAt(index) == '0')
                break;

            String part = s.substring(index, i + 1);

            // each part must be at most 255
            if (Integer.parseInt(part) > 255)
                break;

            // choose
            int len = sb.length();
            sb.append(part).append('.');

            backtrack(s, i + 1, parts + 1, sb, combinations);

            // backtrack
            sb.setLength(len);
        }
    }

    public static void main(String[] args) {
        String s = "25525511135";

        List<String> result = restoreIpAddresses(s);

        System.out.println(result);
        // Expected (any order): [255.255.11.135, 255.255.111.35]
    }
}