package recursion_backtracking.divide_conquer;

/**
 * Problem   : 140. Word Break II
 * Link      : https://leetcode.com/problems/word-break-ii/
 * Difficulty: Hard
 * Pattern   : Backtracking — cut a prefix, recurse on the rest
 *
 * Key idea:
 *   - Put wordDict in a HashSet for O(1) lookup.
 *   - From idx, try every end: piece = s.substring(idx, end + 1).
 *     If it's a word → add to path, recurse from end + 1, remove.
 *   - idx == s.length() → save String.join(" ", path).
 *   - Need ALL sentences → void + collect (like N-Queens),
 *     not boolean (that's Word Break I).
 *
 * Follow-up: memoise HashMap<Integer, List<String>> on start index
 *            (same suffix is re-solved from many paths) → top-down DP.
 *
 * Time : TBD (complexity drill)
 * Space: TBD (complexity drill)
 *
 * Mistake: first plan returned true/false (Word Break I) instead of collecting every sentence.
 * Result : With hint (code written solo)
 * Date   : 17 Dec 2026
 */

import java.util.*;

public class GenerateValidWordBreaks {
    public List<String> wordBreak(String s, List<String> wordDict) {
        List<String> ans = new ArrayList<>();
        HashSet<String> set = new HashSet<>(wordDict);

        List<String> path = new ArrayList<>();

        helper(0, path, s, set, ans);

        return ans;
    }

    private void helper(
            int idx,
            List<String> path,
            String s,
            HashSet<String> set,
            List<String> ans) {

        if (idx == s.length()) {
            ans.add(String.join(" ", path));
            return;
        }

        for (int end = idx; end < s.length(); end++) {

            String word = s.substring(idx, end + 1);

            if (set.contains(word)) {
                path.add(word);
                helper(end + 1, path, s, set, ans);
                path.remove(path.size() - 1);
            }
        }
    }
}
