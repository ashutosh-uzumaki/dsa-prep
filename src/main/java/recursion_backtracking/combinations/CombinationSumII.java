package recursion_backtracking.combinations;

/*
 * 40. Combination Sum II | Pattern: Backtracking (order doesn't matter, use once, skip duplicates)
 * Link: https://leetcode.com/problems/combination-sum-ii/
 *
 * Invariant: sort first so equal values sit together;
 *            loop i from idx; recurse with i + 1 (each element used at most once);
 *            pass target - candidates[i] down; save when target == 0
 *            break if candidates[i] > target (sorted -> everything after is bigger)
 *            skip if i > idx && candidates[i] == candidates[i - 1]
 *            (never start the SAME level with the same value twice)
 *            No used[] needed: order doesn't matter, idx only moves right
 *
 * Time:  O(n · 2^n)  -> each element used once => every path is a subset
 *                       => at most 2^n answers × O(n) copy; target only prunes;
 *                       sort O(n log n) is dropped
 * Space: O(n)        -> recursion depth ≤ n + curr (output excluded)
 *
 * Mistakes I made:
 *  - Passed target unchanged to the recursive call -> target never hit 0 -> empty result
 *  - Wrote candidates[i] > 0 instead of > target -> skipped every element
 *  - Used i > 0 instead of i > idx -> lost [1,1,6]
 *    (a deeper level may reuse an equal value; only the SAME level may not)
 *  - Used continue instead of break for "too big" -> slower (sorted array)
 */

import java.util.*;

public class CombinationSumII {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        generateCombinations(0, new ArrayList<>(), target, ans, candidates);
        return ans;
    }

    private void generateCombinations(int idx, List<Integer> curr, int target, List<List<Integer>> ans, int[] candidates){
        if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(idx >= candidates.length){
            return;
        }

        for(int i=idx; i<candidates.length; i++){
            if(candidates[i] > target || (i > idx && candidates[i] == candidates[i-1])){
                continue;
            }
            curr.add(candidates[i]);
            generateCombinations(i+1, curr, target - candidates[i], ans, candidates);
            curr.removeLast();
        }
    }
}
