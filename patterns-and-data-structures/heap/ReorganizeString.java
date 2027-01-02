package patterns.heap;

import java.util.*;

public class ReorganizeString {
    /*
     * Problem : Reorganize String
     * LeetCode : #767
     * Link:
     * https://leetcode.com/problems/reorganize-string/
     * Pattern : Max Heap + Hold Previous (Greedy)
     * Difficulty : Medium
     * Date Solved: 31-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Count the letters and always append the most frequent one
     * that was not used in the last step.
     * - Poll the top pair, append it, decrease its count.
     * - Put the previous pair back if it still has copies.
     * - Keep the current pair as prev for one turn.
     * - If the result is shorter than s, return "".
     *
     * Why It Works:
     * Holding the last letter out of the heap means it can't be
     * placed twice in a row. Using the most frequent letter
     * first spreads it out.
     *
     * Example: s = "aaabbc"
     *
     * append a, b, a, c, b, a
     *
     * Result: "abacba" (ties can give another valid answer)
     *
     * Pattern Insight:
     * "No two adjacent the same" is like Task Scheduler with
     * n = 1.
     * Impossible when maxFreq > (length + 1) / 2.
     *
     * Mistake I Made:
     * - Never put the polled pair back in the heap
     * - Called peek() on an empty heap
     * - Returned a partial string instead of ""
     *
     * Time Complexity: O(n log 26) = O(n)
     * Space Complexity: O(n) // output; heap and map are O(26)
     */

    static class Pair implements Comparable<Pair> {
        Character ch;
        int freq;

        Pair(Character ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }

        public int compareTo(Pair other) {
            return other.freq - this.freq; // maxHeap
        }
    }

    public static String reorganizeString(String s) {
        StringBuilder sb = new StringBuilder();
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>();
        HashMap<Character, Integer> map = new HashMap<>();
        Pair prev = null;

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            maxHeap.offer(new Pair(entry.getKey(), entry.getValue()));
        }

        while (!maxHeap.isEmpty()) {
            Pair pair = maxHeap.poll();
            sb.append(pair.ch);
            pair.freq--;

            if (prev != null && prev.freq > 0)
                maxHeap.offer(prev);

            prev = pair;
        }

        return sb.length() == s.length() ? sb.toString() : "";
    }

    public static void main(String[] args) {
        System.out.println(reorganizeString("aab")); // Expected: aba
        System.out.println("[" + reorganizeString("aaab") + "]"); // Expected: []
        System.out.println(reorganizeString("aaabbc")); // Expected: any valid, e.g. abacba
    }
}