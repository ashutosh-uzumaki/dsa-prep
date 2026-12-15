package recursion_backtracking.search_trees;

/*
 * 491. Non-decreasing Subsequences | Pattern: Backtracking (loop from start, can't sort)
 * Link: https://leetcode.com/problems/non-decreasing-subsequences/
 *
 * Invariant: loop i from start; recurse with i + 1; save a copy whenever size >= 2 (no return)
 *            take nums[i] only if curr is empty OR nums[i] >= last element
 *            Can't sort (it would change which subsequences exist) ->
 *            per-level HashSet, created INSIDE each call: same value at same level -> skip;
 *            a deeper level has its own set, so [4,7,7] is still allowed
 *
 * Time:  O(n · 2^n)  -> every subsequence is a subset: at most 2^n × O(n) copy
 * Space: O(n^2) worst -> n levels deep, each level's HashSet holds up to n values
 *
 * Mistakes I made:
 *  - Wrote !curr.isEmpty() && ... -> blocked the first pick -> empty result (needs ||)
 *  - Checked seen.contains but never called seen.add -> duplicates came through
 */

import java.util.*;
public class NonDecreasingSubsequence {
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        generateSubsequence(0, new ArrayList<>(), ans, nums);
        return ans;
    }

    private void generateSubsequence(int start, List<Integer> curr, List<List<Integer>> ans, int[] nums){
        if(curr.size() >= 2){
            ans.add(new ArrayList<>(curr));
        }

        if(start >= nums.length){
            return;
        }
        HashSet<Integer> seen = new HashSet<>();
        for(int i=start; i<nums.length; i++){
            if(curr.isEmpty() || nums[i] >= curr.get(curr.size() - 1)){
                if(seen.contains(nums[i])){
                    continue;
                }
                seen.add(nums[i]);
                curr.add(nums[i]);
                generateSubsequence(i + 1, curr, ans, nums);
                curr.removeLast();
            }
        }
    }
}
