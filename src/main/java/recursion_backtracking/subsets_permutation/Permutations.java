package recursion_backtracking.subsets_permutation;

/*
 * 46. Permutations | Pattern: Backtracking (order matters, used[])
 * Link: https://leetcode.com/problems/permutations/
 *
 * Invariant: fill one position per level; loop i from 0 (any unused element can go next);
 *            skip if used[i]; choose -> explore -> undo
 *            used[] is indexed by POSITION, not value (negatives don't matter)
 * Alt (swap): for i in [idx, n): swap(idx, i); recurse(idx + 1); swap back
 *
 * Time:  O(____)  -> ____ leaves × ____ per leaf
 * Space: O(____)  -> ____ (output excluded)
 *
 * Mistakes I made:
 *  - Swap version: recursed with i instead of idx + 1 -> infinite recursion
 *  - Confused "order matters" (loop from 0) with Subsets (loop from start)
 */

import java.util.*;

public class Permutations {
    private final List<List<Integer>> ans = new ArrayList<>();
    private boolean[] used;
    public List<List<Integer>> permute(int[] nums) {
        used = new boolean[nums.length];
        generatePermutations(new ArrayList<>(), used, nums);
        return ans;
    }

    private void generatePermutations(List<Integer> curr, boolean[] used, int[] nums){
        if(curr.size() == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=0; i<nums.length; i++){
            if(used[i])continue;

            used[i] = true;
            curr.add(nums[i]);
            generatePermutations(curr, used, nums);
            curr.removeLast();
            used[i] = false;
        }
    }
}
