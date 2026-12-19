package two_pointers;

/**
 * Problem   : 2444. Count Subarrays With Fixed Bounds
 * Link      : https://leetcode.com/problems/count-subarrays-with-fixed-bounds/
 * Difficulty: Hard
 * Pattern   : Sliding window — counting subarrays by fixing the right end
 *
 * Key idea:
 *   - For each right end r, count how many LEFT starts make nums[l..r] valid.
 *   - Track three indices (all start at -1):
 *       lastBad = last index with a value < minK or > maxK
 *       lastMin = last index where nums[i] == minK
 *       lastMax = last index where nums[i] == maxK
 *   - Valid starts: lastBad + 1  …  min(lastMin, lastMax)
 *     → count += max(0, min(lastMin, lastMax) - lastBad)
 *   - A bad element wipes out every start before it.
 *
 * Time : O(n). One pass, O(1) per index.
 * Space: O(1). Three indices + the count (use long).
 *
 * Mistake: thought +1 per step once both bounds were seen. Many starts can be valid
 *          for the same r (e.g. [1,1,1,1], minK = maxK = 1 → 10, not 4).
 * Result : With hint
 * Date   : 19 Dec 2026
 */

public class SubarraysWithFixedBounds {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        int count = 0;
        int lMin = -1;
        int lMax = -1;
        int lastBad = -1;
        for(int i=0; i<nums.length; i++){
            if(nums[i] < minK || nums[i] > maxK){
                lastBad = i;
            }
            if(nums[i] == minK){
                lMin = i;
            }
            if(nums[i] == maxK){
                lMax = i;
            }
            count += Math.max(0, Math.min(lMin, lMax) - lastBad);
        }
        return count;
    }
}
