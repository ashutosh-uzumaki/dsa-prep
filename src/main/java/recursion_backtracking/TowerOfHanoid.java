package recursion_backtracking;

/**
 * Problem   : Tower of Hanoi (GFG)
 * Difficulty: Medium
 * Pattern   : Recursion — trust the recursion (solve n via n-1)
 *
 * Key idea:
 *   - To move disk n from → to, the top n-1 must first be on the spare rod.
 *   - hanoi(n-1, from, aux, to)   // spare = destination (get them out of the way)
 *   - move disk n: from → to
 *   - hanoi(n-1, aux, to, from)   // spare = source (put them back on top)
 *   - Each call uses all 3 rods exactly once.
 *   - Base: n == 0 → 0 moves.
 *
 * Moves: 2 · moves(n-1) + 1 = 2^n - 1  →  closed form (1 << n) - 1
 *
 * Time : O(2^n). 2 calls per level, n levels → 2^n - 1 calls, O(1) each.
 * Space: O(n). Recursion depth n.
 *
 * Mistake: 3rd step started from A instead of B (the n-1 disks are on the spare rod by then).
 * Result : With hint
 * Date   : 18 Dec 2026
 */

public class TowerOfHanoid {
    public int towerOfHanoi(int n, int from, int to, int aux) {
        // code here
        if(n == 0){
            // System.out.println("move disk "+n+" from rod "+from+" to rod "+to);
            return 0;
        }

        int moves = towerOfHanoi(n - 1, from, aux, to);
        moves += 1;
        moves += towerOfHanoi(n - 1, aux, to, from);

        return moves;
    }
}
