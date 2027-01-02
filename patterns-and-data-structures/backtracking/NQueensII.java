package patterns.backtracking;

import java.util.Arrays;

public class NQueensII {
    /*-
     * Problem : N-Queens II
     * LeetCode : #52
     * Link:
     * https://leetcode.com/problems/n-queens-ii/
     * Pattern : Recursion + Backtracking (Count Solutions)
     * Difficulty : Hard
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Same placement logic as N-Queens (#51), but return
     * the number of solutions instead of the boards.
     * - Place one queen per column, from left to right.
     * - For currentCol, try every row.
     * - If safe, place 'Q', add the count from the next
     *   column, then reset to '.' (backtrack).
     * - When currentCol == n, return 1.
     *
     * Why It Works:
     * Each call returns how many solutions can be completed
     * from the current board. Adding the counts over all
     * safe rows gives the total for that column, and each
     * full placement is counted exactly once.
     *
     * Recursion tree for n = 4 (node = queen rows so far,
     * number after = = value returned):
     *
     * []  = 2
     * ├── 0      = 0
     * │   ├── 0,2       = 0
     * │   └── 0,3       = 0
     * │       └── 0,3,1 = 0
     * ├── 1      = 1
     * │   └── 1,3,0,2   = 1  (solution)
     * ├── 2      = 1
     * │   └── 2,0,3,1   = 1  (solution)
     * └── 3      = 0
     *     ├── 3,0       = 0
     *     │   └── 3,0,2 = 0
     *     └── 3,1       = 0
     *
     * Result: 2
     *
     * Pattern Insight:
     * This is backtracking that counts instead of collects.
     * Key idea:
     * - Base case returns 1.
     * - Each level sums its children with count +=.
     * - No result list and no board copying needed.
     * Compare with N-Queens (#51): same tree and safety
     * check, only the return value differs.
     *
     * Mistake I Made:
     * - Passed int result into backtrack and did result++.
     *   Java passes int by value, so the caller's result
     *   stayed 0. Return the count instead.
     * - Wrote result.length on a List. Use result.size().
     *
     * Time Complexity: O(n * n!) // about n! placements, O(n) safety check
     * Space Complexity: O(n^2) // board + O(n) recursion stack
     */

    // Count the ways to place n queens so that none attack each other.

    public static int totalNQueens(int n) {
        char[][] board = new char[n][n];

        // start with an empty board
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        return backtrack(0, board);
    }

    private static int backtrack(int currentCol, char[][] board) {
        int n = board.length;

        // base case: a queen in every column, one solution
        if (currentCol == n) {
            return 1;
        }

        int count = 0;

        for (int currentRow = 0; currentRow < n; currentRow++) {
            if (safeToPlace(currentRow, currentCol, board)) {
                // choose
                board[currentRow][currentCol] = 'Q';

                count += backtrack(currentCol + 1, board);

                // backtrack
                board[currentRow][currentCol] = '.';
            }
        }

        return count;
    }

    // Only columns to the left can contain queens.
    private static boolean safeToPlace(int currentRow, int currentCol, char[][] board) {
        for (int k = 1; k <= currentCol; k++) {
            int col = currentCol - k;

            // upper diagonal
            int row = currentRow - k;
            if (row >= 0 && board[row][col] == 'Q') {
                return false;
            }

            // lower diagonal
            row = currentRow + k;
            if (row < board.length && board[row][col] == 'Q') {
                return false;
            }

            // same row
            if (board[currentRow][col] == 'Q') {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int n = 4;

        System.out.println(totalNQueens(n));
        // Expected: 2
    }
}