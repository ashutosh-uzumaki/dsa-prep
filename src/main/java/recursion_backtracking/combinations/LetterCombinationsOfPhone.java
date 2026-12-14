package recursion_backtracking.combinations;

/*
 * 17. Letter Combinations of a Phone Number | Pattern: Backtracking (one choice per position)
 * Link: https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 *
 * Invariant: idx = which DIGIT we are filling; loop over that digit's letters;
 *            append -> recurse idx + 1 (next DIGIT, not next letter) -> undo;
 *            save when idx == digits.length(); empty input -> empty list
 *
 * Time:  O(n · 4^n)  -> up to 4 letters per digit => 4^n answers × O(n) to build each
 * Space: O(n)        -> recursion depth = number of digits + StringBuilder (output excluded)
 *
 * Mistakes I made:
 *  - Confused depth with width: 4 is the branching (letters per digit),
 *    depth is n (one level per digit) -> space is O(n), not O(4)
 */

import java.util.*;

public class LetterCombinationsOfPhone {
    private static final String[] KEYS = {
            "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        if (digits == null || digits.isEmpty()) return ans;   // "" -> [], not [""]
        backtrack(0, digits, new StringBuilder(), ans);
        return ans;
    }

    private void backtrack(int idx, String digits, StringBuilder curr, List<String> ans) {
        if (idx == digits.length()) {
            ans.add(curr.toString());                          // O(n) copy
            return;
        }
        String letters = KEYS[digits.charAt(idx) - '0'];
        for (char c : letters.toCharArray()) {
            curr.append(c);                                    // choose
            backtrack(idx + 1, digits, curr, ans);             // next digit
            curr.deleteCharAt(curr.length() - 1);              // undo
        }
    }
}
