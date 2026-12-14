package recursion_backtracking.combinations;

/*
 * 22. Generate Parentheses | Pattern: Backtracking (two choices with validity rules)
 * Link: https://leetcode.com/problems/generate-parentheses/
 *
 * Invariant: state = (string so far, open, close)
 *            add '(' only if open < n          (only n opening brackets exist)
 *            add ')' only if close < open      (needs an unmatched '(' before it)
 *            save when length == 2n (open == close == n)
 *            The rules keep every prefix valid, so no invalid string is ever built
 *            No loop: two ifs, each append -> recurse -> deleteCharAt (undo)
 *
 * Time:  O(n · 4^n) upper bound  -> ≤ 2 choices per position, string length 2n
 *                                   => 2^(2n) = 4^n leaves × O(n) to copy
 *        Tighter: Catalan number ≈ 4^n / (n·√n) valid strings (pruning cuts most of the tree)
 * Space: O(n)  -> recursion depth 2n + StringBuilder (output excluded)
 *
 * Mistakes I made:
 *  - Said 2^n: the depth is 2n (n opens + n closes), not n -> 2^(2n) = 4^n
 */

import java.util.*;

public class GenerateParanthesis {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        generateValidParanthesis(0, 0, new StringBuilder(), n, ans);
        return ans;
    }

    private void generateValidParanthesis(int open, int close, StringBuilder curr, int n, List<String> ans){
        if(curr.length() == 2 * n){
            ans.add(curr.toString());
            return;
        }

        if(open < n){
            curr.append('(');
            generateValidParanthesis(open + 1, close, curr, n, ans);
            curr.deleteCharAt(curr.length() - 1);
        }

        if(close < open && close < n){
            curr.append(')');
            generateValidParanthesis(open, close + 1, curr, n, ans);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
