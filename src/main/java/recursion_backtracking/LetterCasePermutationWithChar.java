package recursion_backtracking;

/**
 * Problem   : 784. Letter Case Permutation
 * Link      : https://leetcode.com/problems/letter-case-permutation/
 * Difficulty: Medium
 * Pattern   : Backtracking — Subsets shape on characters (2 choices per letter)
 *
 * Key idea:
 *   - Level = character index.
 *   - Letter → 2 branches (lower, upper); digit → 1 branch; both recurse to idx + 1.
 *   - idx == n → save new String(arr).
 *   - char[] version: overwrite arr[idx] before each recursive call → no undo needed,
 *     because every path resets the slots it reads.
 *   - StringBuilder version: append grows the structure → undo on EVERY branch.
 *
 * Time : O(n · 2^n). At most 2 branches per char → 2^n leaves (2^L, L = letters), O(n) per string.
 * Space: O(n). Recursion depth + char array (output excluded).
 *
 * Mistakes:
 *   - Missing else → letters got a 3rd branch (duplicates).
 *   - Digit branch appended but never undid it.
 *   - Guessed O(3^n): there are only 2 choices, never 3.
 * Result: With hint
 * Date  : 18 Dec 2026
 */


import java.util.*;

public class LetterCasePermutationWithChar {
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        dfs(0, s.toCharArray(), ans);
        return ans;
    }

    private void dfs(int idx, char[] arr, List<String> ans) {
        if (idx == arr.length) {
            ans.add(new String(arr));          // copy the current state
            return;
        }
        if (Character.isLetter(arr[idx])) {
            arr[idx] = Character.toLowerCase(arr[idx]);
            dfs(idx + 1, arr, ans);
            arr[idx] = Character.toUpperCase(arr[idx]);   // overwrite = no undo needed
            dfs(idx + 1, arr, ans);
        } else {
            dfs(idx + 1, arr, ans);            // digit: unchanged
        }
    }
}
