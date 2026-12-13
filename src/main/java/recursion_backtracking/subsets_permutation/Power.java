package recursion_backtracking.subsets_permutation;

/*
 * 50. Pow(x, n) | Pattern: Recursion (divide and conquer, halving)
 * Link: https://leetcode.com/problems/powx-n/
 *
 * Invariant: x^n = half * half (n even), half * half * x (n odd), half = x^(n/2)
 *            Compute half ONCE; calling pow(x, n/2) twice -> 2 branches -> O(n)
 *
 * Time:  O(log n)  -> 1 branch, n halves each call, O(1) work per call
 * Space: O(log n)  -> recursion stack (loop version: O(1))
 *
 * Mistakes I made:
 *  - Negated int n directly: -Integer.MIN_VALUE overflows and stays negative
 *    Fix: long N = n; then negate N
 *  - Mixed up the recursive rule with the loop version's odd/even steps
 */

public class Power {
    public double myPow(double x, int n) {
        long N = n;
        if(n < 0){
            return 1 / calculatePow(x, -N);
        }
        return calculatePow(x, N);
    }

    private double calculatePow(double x, long n){
        if(n == 0){
            return 1;
        }

        double half = calculatePow(x, n/2);
        if(n % 2 == 1){
            return half * half * x;
        }
        return half * half;
    }
}
