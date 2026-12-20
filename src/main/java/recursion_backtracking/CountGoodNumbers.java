package recursion_backtracking;

/**
 * Problem   : 1922. Count Good Numbers
 * Link      : https://leetcode.com/problems/count-good-numbers/
 * Difficulty: Medium
 * Pattern   : Recursion — fast power (Pow's sibling) + counting
 *
 * Key idea:
 *   - Even indices: 5 choices (0, 2, 4, 6, 8). Odd indices: 4 primes (2, 3, 5, 7).
 *   - evenDigits = (n + 1) / 2, oddDigits = n / 2.
 *   - Answer = 5^evenDigits × 4^oddDigits  (mod 1e9 + 7).
 *   - Fast power: half = pow(x, n/2) ONCE; result = half × half; × x if n is odd.
 *     Take % MOD after every multiply; use long to avoid overflow.
 *
 * Variation (no leading zero): split out index 0 → 4 choices there:
 *   answer = 4 × 5^(evenDigits − 1) × 4^oddDigits
 *
 * Time : O(log n). Each power halves the exponent.
 * Space: O(log n). Recursion stack (iterative version is O(1)).
 *
 * Result: With hint (saw the solution 18 Dec, rebuilt from scratch 20 Dec)
 * Date  : 20 Dec 2026
 */

public class CountGoodNumbers {
    private final int MOD = (int)(1e9 + 7);

    public int countGoodNumbers(long n) {
        long evenDigits = (n + 1) / 2;
        long oddDigits = n / 2;

        long count = (pow(5, evenDigits) * pow(4, oddDigits)) % MOD;
        return (int) count;
    }

    private long pow(long x, long n) {
        if (n == 0) return 1;

        long half = pow(x, n / 2);

        long result = (half * half) % MOD;

        if (n % 2 == 1) {
            result = (result * x) % MOD;
        }

        return result;
    }
}
