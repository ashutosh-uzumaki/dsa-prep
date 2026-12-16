package recursion_backtracking.bucket;

/**
 * Problem   : 698. Partition to K Equal Sum Subsets
 * Link      : https://leetcode.com/problems/partition-to-k-equal-sum-subsets/
 * Difficulty: Medium
 * Pattern   : Backtracking — assign each element to one of k buckets
 *
 * Key idea:
 *   - If total % k != 0 → false. target = total / k.
 *   - bucket[k] holds running sums. For nums[idx], try every bucket j
 *     where bucket[j] + nums[idx] <= target; recurse on idx + 1; undo.
 *   - Base case idx == n → true (no bucket overflowed and the sum is k*target,
 *     so every bucket is exactly target).
 *
 * Pruning (needed to avoid TLE):
 *   1. Sort descending: big numbers fail fast near the top of the tree.
 *   2. After undo, if bucket[j] == 0 → break. Empty buckets are identical,
 *      so if one empty bucket failed, every other empty bucket fails too.
 *
 * Time : O(k^n) worst case. n levels, k branches each; pruning makes it far faster in practice.
 * Space: O(n + k). Recursion depth n + bucket array k.
 *
 * Mistakes:
 *   - Thought "check target appears k times". Wrong, because a group can hold several numbers.
 *   - Used nums[i] (bucket index) instead of nums[idx] in the fit check.
 *   - TLE without the empty-bucket break.
 *
 * Related: 473. Matchsticks to Square (same problem, k = 4)
 * Date     : 16 Dec 2026
 */

import java.util.*;

public class ParitionArrayToKEqualSubsetSum {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int totalSum = Arrays.stream(nums).sum();
        Arrays.sort(nums);
        if(totalSum % k != 0){
            return false;
        }

        int target = totalSum / k;
        int[] bucket = new int[k];

        return canPartition(nums.length-1, bucket, target, k, nums);
    }

    private boolean canPartition(int idx, int[] bucket, int target, int k, int[] nums){
        if(idx < 0)return true;

        for(int i=0; i<k; i++){
            if(bucket[i] + nums[idx] > target){
                continue;
            }
            bucket[i] += nums[idx];
            if(canPartition(idx - 1, bucket, target, k, nums)){
                return true;
            }
            bucket[i] -= nums[idx];
            if(bucket[i] == 0)break;
        }
        return false;
    }
}
