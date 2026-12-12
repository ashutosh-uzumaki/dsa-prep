package recursion_backtracking.subsets_permutation;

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
