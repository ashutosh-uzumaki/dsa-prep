package recursion_backtracking.backtracking;

import java.util.*;

public class NQueens {
    List<List<String>> finalBoard = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }
        solve(board, n, 0);
        return finalBoard;
    }

    public void solve(char[][] board, int n, int row) {
        if (row == n) {
            // Add the current valid board configuration to the result
            finalBoard.add(constructBoard(board));
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isValid(board, n, row, col)) {
                // Place queen and move to the next row
                board[row][col] = 'Q';
                solve(board, n, row + 1);
                // Backtrack
                board[row][col] = '.';
            }
        }
    }

    private boolean isValid(char[][] board, int n, int row, int col) {
        // Check if there's a queen in the same column
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // Check if there's a queen in the left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // Check if there's a queen in the right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    private List<String> constructBoard(char[][] board) {
        List<String> result = new ArrayList<>();
        for (char[] row : board) {
            result.add(new String(row));
        }
        return result;
    }
}
