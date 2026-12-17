package recursion_backtracking.backtracking;

/**
 * Problem   : 79. Word Search
 * Link      : https://leetcode.com/problems/word-search/
 * Difficulty: Medium
 * Pattern   : Backtracking on a grid — mark, explore 4 directions, restore
 *
 * Key idea:
 *   - Try every cell as the start with k = 0.
 *   - k = number of letters matched so far. On a match: mark the cell '#',
 *     recurse into the 4 neighbours with k + 1, then restore the letter.
 *   - Check k == word.length() BEFORE the bounds check (the last match can sit on the edge).
 *   - '#' never equals a letter → no separate visited[] needed.
 *
 * Restore vs flood fill: here we unmark, because a cell can belong to a different path;
 * in flood fill (islands) we never unmark.
 *
 * Time : O(m · n · 3^L). m·n start cells; first step 4 ways, then 3 (can't go back), L letters deep.
 * Space: O(L). Recursion depth = word length.
 *
 * Mistake: couldn't see how k increases → it only goes up when stepping into a neighbour after a match.
 * Result : With hint
 * Date   : 17 Dec 2026
 */

public class WordSearch {
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++)
            for (int j = 0; j < board[0].length; j++)
                if (dfs(board, word, i, j, 0)) return true;
        return false;
    }

    private boolean dfs(char[][] board, String word, int i, int j, int k) {
        if (k == word.length()) return true;

        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length) return false;
        if (board[i][j] != word.charAt(k)) return false;

        char saved = board[i][j];
        board[i][j] = '#';

        boolean found = dfs(board, word, i + 1, j, k + 1)
                || dfs(board, word, i - 1, j, k + 1)
                || dfs(board, word, i, j + 1, k + 1)
                || dfs(board, word, i, j - 1, k + 1);

        board[i][j] = saved;
        return found;
    }
}
