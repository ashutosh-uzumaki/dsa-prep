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
    private final List<List<Integer>> ans = new ArrayList<>();
    private boolean[] used;
    public List<List<Integer>> permuteUnique(int[] nums) {
        used = new boolean[nums.length];
        Arrays.sort(nums);
        generateUniquePermutations(new ArrayList<>(), used, nums);
        return ans;
    }

    private void generateUniquePermutations(List<Integer> curr, boolean[] used, int[] nums){
        if(curr.size() == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=0; i<nums.length; i++){
            if(used[i] ||  (i > 0 && nums[i] == nums[i-1] && !used[i-1])){
                continue;
            }
            used[i] = true;
            curr.add(nums[i]);
            generateUniquePermutations(curr, used, nums);
            used[i] = false;
            curr.removeLast();
        }
    }
}
