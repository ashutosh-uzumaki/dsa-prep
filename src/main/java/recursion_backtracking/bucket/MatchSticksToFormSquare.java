package recursion_backtracking.bucket;

/**
 * Problem   : 473. Matchsticks to Square
 * Link      : https://leetcode.com/problems/matchsticks-to-square/
 * Difficulty: Medium
 * Pattern   : Backtracking — assign each element to one of k buckets (k = 4)
 *
 * Key idea: Partition to K Equal Sum Subsets with k = 4, side = total / 4.
 *   Upfront: < 4 sticks, total % 4 != 0, longest > side → false.
 *   Sort DESC; try each stick in each of 4 sides; skip if it overflows; undo;
 *   break when the side is empty after undo (empty sides are identical).
 *
 * Time : O(4^n) worst. n sticks, 4 choices each; pruning makes n = 15 pass.
 * Space: O(n). Recursion depth n; 4 buckets are constant.
 *
 * Related : 698. Partition to K Equal Sum Subsets
 * Result  : Solo
 * Date    : 17 Dec 2026
 */

import java.util.*;

public class MatchSticksToFormSquare {
    public boolean makesquare(int[] matchsticks) {
        int totalSum = Arrays.stream(matchsticks).sum();
        Arrays.sort(matchsticks);
        if(totalSum % 4 != 0){
            return false;
        }
        int target = totalSum / 4;
        int[] bucket = new int[4];
        return helper(0, bucket, target, matchsticks);
    }

    private boolean helper(int idx, int[] bucket, int target, int[] matchsticks){
        if(idx >= matchsticks.length){
            return true;
        }

        for(int i=0; i<4; i++){
            if(bucket[i] + matchsticks[idx] > target){
                continue;
            }
            bucket[i] += matchsticks[idx];
            if(helper(idx + 1, bucket, target, matchsticks)){
                return true;
            }
            bucket[i] -= matchsticks[idx];
            if(bucket[i] == 0){
                break;
            }
        }

        return false;
    }
}
