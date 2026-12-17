package recursion_backtracking.divide_conquer;

/**
 * Problem   : 241. Different Ways to Add Parentheses
 * Link      : https://leetcode.com/problems/different-ways-to-add-parentheses/
 * Difficulty: Medium
 * Pattern   : Recursion — divide and conquer (split at each operator)
 *
 * Key idea:
 *   - Each operator takes a turn as the LAST operation to run.
 *   - left  = solve(e.substring(0, i)), right = solve(e.substring(i + 1)).
 *   - Combine EVERY a in left with EVERY b in right using that operator
 *     (a side's list = every way that side can be bracketed).
 *   - Base case: no operator in e → return [parseInt(e)].
 *   - No add/undo: each call builds and RETURNS its own list.
 *
 * Time : TBD (complexity drill)
 * Space: TBD (complexity drill)
 *
 * Mistakes:
 *   - Didn't see why pairing is needed. It matters once a side has several bracketings,
 *     e.g. "2*3-4*5" → right side "3-4*5" gives [-5, -17].
 *   - substring(i) kept the operator → right side must be substring(i + 1).
 *
 * Optional follow-up: memoise with a HashMap<String, List<Integer>> (same substrings repeat).
 * Result: With hint
 * Date  : 17 Dec 2026
 */

import java.util.*;

public class WaysToAddParanthesis {
    public List<Integer> diffWaysToCompute(String expression) {
        return helper(expression);
    }

    private List<Integer> helper(String e){
        List<Integer> res = new ArrayList<>();
        for(int i=0; i<e.length(); i++){
            if(e.charAt(i) == '+' || e.charAt(i) == '-' || e.charAt(i) == '*'){
                List<Integer> left = helper(e.substring(0, i));
                List<Integer> right = helper(e.substring(i + 1));
                char c = e.charAt(i);
                for(int numA: left){
                    int value = 0;
                    for(int numB: right){
                        if(c == '+'){
                            value = numA + numB;
                        }else if(c == '-'){
                            value = numA - numB;
                        }else{
                            value = numA * numB;
                        }
                        res.add(value);
                    }
                }
            }
        }
        if(res.isEmpty()){
            res.add(Integer.parseInt(e));
        }
        return res;
    }
}
