package recursion_backtracking.subsets_permutation;

/*
 * 78. Subsets | Pattern: Backtracking (take / skip)
 * Link: https://leetcode.com/problems/subsets/
 *
 * Invariant: at index idx, decide take or skip nums[idx];
 *            leaf when idx == n -> add a COPY of curr to ans
 *
 * Time:  O(n · 2^n)  -> 2^n leaves × O(n) copy at each leaf
 * Space: O(n)        -> call stack depth n + curr up to n (output excluded)
 *
 * Mistakes I made:
 *  - Stopped the tree one level early (f(1) is NOT a base case; check each node's own n)
 *  - Remember: ans.add(curr) without a copy -> all entries point to one list
 */

import java.util.*;

public class Subsets {
    private final List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        generateSubsets(0, new ArrayList<>(), nums);
        return ans;
    }

    private void generateSubsets(int idx, List<Integer> curr, int[] nums){
        if(idx >= nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[idx]);
        generateSubsets(idx + 1, curr, nums);
        curr.removeLast();
        generateSubsets(idx + 1, curr, nums);
    }
}
