package patterns.slidingwindow;

public class MaximumPointsYouCanObtainFromCards {
    /*
     * Problem : Maximum Points You Can Obtain from Cards
     * LeetCode : #1423
     * Link:
     * https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
     * Pattern : Sliding Window / Two Pointers
     * Difficulty : Medium
     * Date Solved: 06-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * - Calculate the sum of the first k cards from the left
     * - Store this sum as the initial maximum
     * - Gradually replace cards selected from the left with cards
     * selected from the right
     * - In each iteration, remove one card from the left selection
     * and add one card from the right end
     * - Update the maximum sum after each replacement
     *
     * Why It Works:
     * Since we can take cards only from the two ends, every valid
     * selection consists of some cards from the beginning and the
     * remaining cards from the end.
     *
     * By starting with k cards from the left and replacing them
     * one by one with cards from the right, we check every possible
     * selection of k cards.
     *
     * Pattern Insight:
     * This is a sliding window / two-pointer approach.
     * Instead of recalculating the sum for every possible selection,
     * we update the current sum by removing one left card and adding
     * one right card.
     *
     * There are k + 1 possible selections, so we can check all of
     * them in O(k) time.
     *
     * Mistake I Made:
     * No specific mistake recorded.
     *
     * Time Complexity: O(k)
     * Space Complexity: O(1)
     */

    public static int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;

        int currSum = 0;

        for (int i = 0; i < k; i++) {
            currSum += cardPoints[i];
        }

        int maxSum = currSum;

        // Replace left cards with right cards
        for (int i = 0; i < k; i++) {
            currSum -= cardPoints[k - 1 - i];
            currSum += cardPoints[n - 1 - i];

            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int[] cardPoints = { 1, 2, 3, 4, 5, 6, 1 };
        int k = 3;

        System.out.println(maxScore(cardPoints, k));
    }
}