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
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        boolean[] used = new boolean[n];
        helper(used, new ArrayList<>(), ans, nums);
        return ans;
    }

    private void helper(boolean[] used, List<Integer> path, List<List<Integer>> ans, int[] nums) {
        if (path.size() == nums.length) {
            ans.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            path.add(nums[i]);
            helper(used, path, ans, nums);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }
}
