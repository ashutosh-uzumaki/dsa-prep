package recursion_backtracking.subsets_permutation;

/*
 * 90. Subsets II | Pattern: Backtracking (take / skip + skip duplicates)
 * Link: https://leetcode.com/problems/subsets-ii/
 *
 * Invariant: sort first so copies are adjacent;
 *            take as usual (idx + 1);
 *            skip jumps past ALL copies of nums[idx]
 *            (next = idx + 1; while next < n && nums[next] == nums[idx] -> next++)
 *            Rule: skip a value -> skip every copy of it
 *
 * Time:  O(n · 2^n)  -> worst case no duplicates = 2^n leaves × O(n) copy;
 *                       sort O(n log n) is dropped
 * Space: O(n)        -> call stack depth n + curr up to n (output excluded)
 *
 * Mistakes I made:
 *  - Forgot to sort
 *  - Compared backwards (nums[idx - 1]) -> crash at idx 0 and wrong skip logic
 *  - No extra "used" storage needed: idx only moves right, so position remembers
 */

import java.util.*;

public class UniqueSubsets {
    private final List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        generateUniqueSubsets(0, new ArrayList<>(), nums);
        return ans;
    }

    private void generateUniqueSubsets(int idx, List<Integer> curr, int[] nums){
        if(idx >= nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[idx]);
        generateUniqueSubsets(idx+1, curr, nums);
        curr.removeLast();
        int next = idx + 1;
        while(next < nums.length && nums[idx] == nums[next]){
            next += 1;
        }
        generateUniqueSubsets(next, curr, nums);
    }
}
