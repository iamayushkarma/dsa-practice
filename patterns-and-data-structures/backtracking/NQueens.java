package patterns.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueens {
    /*-
     * Problem : N-Queens
     * LeetCode : #51
     * Link:
     * https://leetcode.com/problems/n-queens/
     * Pattern : Recursion + Backtracking (Grid Placement)
     * Difficulty : Hard
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Place one queen per column, from left to right.
     * - Fill the board with '.'.
     * - For currentCol, try every row.
     * - If the square is safe, place 'Q', recurse to the
     *   next column, then reset it to '.' (backtrack).
     * - When currentCol == n, convert the board to a list
     *   of strings and add it to the result.
     *
     * Why It Works:
     * Each column gets exactly one queen, so two queens
     * never share a column. Columns to the right are still
     * empty, so only three directions on the left need
     * checking: upper diagonal, lower diagonal, same row.
     * Every safe row is tried, so no solution is missed.
     *
     * Recursion tree for n = 4 (values are the queen's row
     * in each column):
     *
     * []
     * ├── 0
     * │   ├── 0,2       x no safe row in col 2
     * │   └── 0,3
     * │       └── 0,3,1 x no safe row in col 3
     * ├── 1
     * │   └── 1,3
     * │       └── 1,3,0
     * │           └── 1,3,0,2  -> solution
     * ├── 2
     * │   └── 2,0
     * │       └── 2,0,3
     * │           └── 2,0,3,1  -> solution
     * └── 3
     *     ├── 3,0
     *     │   └── 3,0,2 x no safe row in col 3
     *     └── 3,1       x no safe row in col 2
     *
     * Result: [..Q., Q..., ...Q, .Q..],
     *         [.Q.., ...Q, Q..., ..Q.]
     *
     * Pattern Insight:
     * This is backtracking on a grid with a safety check.
     * Key idea:
     * - Depth of the tree = column number.
     * - Branches at each level = rows.
     * - Check before placing, to prune early.
     * - The board is shared, so undo every placement.
     * Compare with Palindrome Partitioning (#131): both
     * validate a choice before recursing, but here the
     * check depends on all earlier choices.
     *
     * Mistake I Made:
     * - In the same row check, used board[row][col] instead
     *   of board[currentRow][col]. row still held the lower
     *   diagonal value, so the row was never checked and the
     *   index could go out of bounds.
     *
     * Time Complexity: O(n * n!) // about n! placements, O(n) safety check
     * Space Complexity: O(n^2) // board, excluding result
     */

    // Find all ways to place n queens so that none attack each other.

    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];

        // start with an empty board
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        backtrack(0, board, result);

        return result;
    }

    private static void backtrack(int currentCol, char[][] board,
            List<List<String>> result) {
        int n = board.length;

        // base case: a queen in every column
        if (currentCol == n) {
            buildBoard(board, result);
            return;
        }

        for (int currentRow = 0; currentRow < n; currentRow++) {
            if (safeToPlace(currentRow, currentCol, board)) {
                // choose
                board[currentRow][currentCol] = 'Q';

                backtrack(currentCol + 1, board, result);

                // backtrack
                board[currentRow][currentCol] = '.';
            }
        }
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

    // Convert the char board into a list of row strings.
    private static void buildBoard(char[][] board, List<List<String>> result) {
        List<String> current = new ArrayList<>();

        for (int i = 0; i < board.length; i++) {
            current.add(new String(board[i]));
        }

        result.add(current);
    }

    public static void main(String[] args) {
        int n = 4;

        List<List<String>> result = solveNQueens(n);

        System.out.println(result);
        // Expected (any order): [[..Q., Q..., ...Q, .Q..], [.Q.., ...Q, Q..., ..Q.]]
    }
}