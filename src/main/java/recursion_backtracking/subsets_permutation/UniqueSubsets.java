package recursion_backtracking.subsets_permutation;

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
