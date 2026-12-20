package recursion_backtracking.subsets_permutation;

/*
 * 47. Permutations II | Pattern: Backtracking (order matters + duplicates)
 * Link: https://leetcode.com/problems/permutations-ii/
 *
 * Invariant: sort; loop from 0; skip if used[i];
 *            skip if i > 0 && nums[i] == nums[i-1] && !used[i-1]
 *            Twin rule: identical values are placed in original order;
 *            1b may sit only if 1a is already sitting
 *
 * Time:  O(____)  -> worst case all distinct = same as Permutations
 * Space: O(____)  -> ____ (output excluded)
 *
 * Mistakes I made:
 *  - Missed !used[i-1] -> 1b could never be placed -> empty result
 *  - used[i-1] (without !) also passes, but forces reverse order and explores
 *    dead branches -> slower and harder to explain
 *  - Class field + parameter both named used -> the parameter hides the field
 */

import java.util.*;

public class UniquePermutations {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        boolean[] used = new boolean[n];
        Arrays.sort(nums);
        helper(used, new ArrayList<Integer>(), ans, nums);
        return ans;
    }

    private void helper(boolean[] used, List<Integer> path, List<List<Integer>> ans, int[] nums){
        if(path.size() == nums.length){
            ans.add(new ArrayList<>(path));
            return;
        }

        for(int i=0; i<nums.length; i++){
            if(used[i]) continue;
            if(i > 0 && nums[i] == nums[i - 1] && !used[i - 1]){
                continue;
            }

            used[i] = true;
            path.add(nums[i]);
            helper(used, path, ans, nums);
            used[i] = false;
            path.remove(path.size() - 1);
        }
    }
}
