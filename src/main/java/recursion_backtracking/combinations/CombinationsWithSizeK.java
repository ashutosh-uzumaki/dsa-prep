package recursion_backtracking.combinations;

/*
 * 216. Combination Sum III | Pattern: Backtracking (choose k of 1..9, use once)
 * Link: https://leetcode.com/problems/combination-sum-iii/
 *
 * Invariant: loop i from start to 9; recurse with i + 1 (each number once);
 *            stop when curr.size() == k -> save only if n == 0, return either way;
 *            break when i > n (later numbers are bigger)
 *            No sort / skip-duplicates / used[]: 1..9 are distinct and already in order
 *
 * Time:  O(k · C(9,k))  -> at most C(9,k) answers × O(k) copy; bounded by 2^9 = 512
 * Space: O(k)           -> recursion stops at depth k + curr (output excluded)
 *
 * Mistakes I made:
 *  - Wanted to sort + skip duplicates: not needed when the input has no repeats
 *  - Planned curr.size() > k: stop at == k instead, one level earlier
 */

import java.util.*;

public class CombinationsWithSizeK {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        generateCombinations(1, new ArrayList<>(), ans, k, n);
        return ans;
    }

    private void generateCombinations(int start, List<Integer> curr, List<List<Integer>> ans, int k, int n){
        if(curr.size() == k){
            if(n == 0){
                ans.add(new ArrayList<>(curr));
            }
            return;
        }

        for(int i=start; i<=9; i++){
            if(i > n){
                break;
            }
            curr.add(i);
            generateCombinations(i + 1, curr, ans, k, n - i);
            curr.removeLast();
        }
    }
}
