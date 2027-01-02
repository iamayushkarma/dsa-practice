package patterns.sorting;

/**
 * Problem: Custom Sort String
 * LeetCode #: 791
 * Link: https://leetcode.com/problems/custom-sort-string/
 * Pattern: Partition with Placed Pointer (Swap to Front)
 * Difficulty: Medium
 * Date Solved: 09-Dec-2026
 *
 * Revision:
 * [ ] Day 3
 * [ ] Day 7
 * [ ] Day 14
 *
 * My Approach:
 * - Convert s into a char array so it can be rearranged in place.
 * - Keep a pointer placed = 0, the next free slot at the front.
 * - Traverse order from left to right:
 *   - For each character ch, scan the array from placed to the end.
 *   - Whenever charr[j] == ch, swap it with charr[placed] and do placed++.
 * - Characters of order that do not exist in s match nothing, so nothing happens.
 * - Characters of s that are not in order stay after placed, in any order.
 * - Return the new String built from the char array.
 *
 * Why It Works:
 * - Everything before placed is already settled and never touched again.
 * - Processing order in sequence guarantees that the matched characters
 *   appear in the exact relative order given by order.
 * - Scanning the whole range placed..m-1 for each ch moves every
 *   occurrence of ch, not just the first one.
 * - The element swapped into index j came from placed, and it cannot be ch,
 *   because everything in placed..j-1 was already checked and did not match.
 *   So skipping a re-check at j never misses an occurrence.
 *
 * Pattern Insight:
 * - "Move items that match a priority to the front" is a partition problem.
 * - A placed pointer splits the array into settled | unsettled parts.
 * - The same shape works for Move Zeroes, Dutch Flag, and partition by
 *   predicate. Only the match condition and the source of priorities change.
 * - If s were very large, a frequency array of 26 letters would give O(n + m).
 *
 * Mistake I Made:
 * - Used the index i of order as the slot in charr. That slot is only correct
 *   if every char of order exists in s. Needs a separate placed pointer.
 * - Checked charr[end] when the char was missing, so end == m and it threw
 *   ArrayIndexOutOfBoundsException.
 * - Used continue without i++ in a while loop, which loops forever.
 * - Moved only one occurrence of each char (failed on order = "kqep",
 *   s = "pekeq" because of the two e's).
 *
 * Time Complexity:
 * - Let n = order.length() and m = s.length().
 * - For each char of order, scan up to m characters: O(n * m)
 * - Both are at most 200 in this problem, so this is fine.
 *
 * Space Complexity:
 * - O(m) for the char array copy of s.
 * - Auxiliary space beyond that: O(1).
 */

class CustomSortString {

    public String customSortString(String order, String s) {
        int i = 0;
        int n = order.length();
        char[] charr = s.toCharArray();
        int m = charr.length;
        int placed = 0;

        while (i < n) {
            char ch = order.charAt(i);
            for (int j = placed; j < m; j++) {
                if (ch == charr[j]) {
                    char temp = charr[j];
                    charr[j] = charr[placed];
                    charr[placed] = temp;
                    placed++;
                }
            }
            i++;
        }

        return new String(charr);
    }
}
