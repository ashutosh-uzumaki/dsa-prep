package recursion_backtracking.combinations;

/*
 * 39. Combination Sum | Pattern: Backtracking (order doesn't matter + reuse)
 * Link: https://leetcode.com/problems/combination-sum/
 *
 * Invariant: loop i from idx (order doesn't matter -> no [3,2,2] after [2,2,3]);
 *            recurse with i, not i + 1 (same number may be picked again);
 *            base case: target == 0 -> save a copy; target < 0 -> stop
 *            Sort + break once candidates[i] > target (everything after is bigger)
 *
 * Time:  O(____)  -> ____ branches per node, depth up to ____
 * Space: O(____)  -> ____ (output excluded)
 *
 * Mistakes I made:
 *  - Base case checked idx >= n, which is never true (I always pass i < n)
 *    -> nothing was ever saved; "done" here means target == 0, not idx at end
 */

import java.util.*;

public class CombinationSum {
    private final List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        generateCombinations(0, new ArrayList<>(), candidates, target);
        return ans;
    }

    private void generateCombinations(int idx, List<Integer> curr, int[] candidates, int target){

        if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=idx; i<candidates.length; i++){
            if(target - candidates[i] < 0){
                continue;
            }
            curr.add(candidates[i]);
            generateCombinations(i, curr, candidates, target - candidates[i]);
            curr.removeLast();
        }
    }
}
