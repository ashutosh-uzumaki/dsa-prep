package recursion_backtracking;
/**
 * Problem   : 1823. Find the Winner of the Circular Game (Josephus)
 * Link      : https://leetcode.com/problems/find-the-winner-of-the-circular-game/
 * Difficulty: Medium
 * Pattern   : Recursion — shrink by one, map the answer back
 *
 * Key idea:
 *   - Queue: rotate k-1 friends (poll + offer), poll the k-th, repeat until 1 left.
 *   - Recursion (0-indexed): f(1) = 0; f(n) = (f(n-1) + k) % n; answer = f(n) + 1.
 *   - Seats never move. After a removal only the numbering restarts at the next friend,
 *     so the smaller circle is a fresh problem. "+ k" undoes that shift, "% n" wraps around.
 *   - Iterative: w = 0; for i = 2..n: w = (w + k) % i; return w + 1.
 *
 * Time : Queue O(n · k) | Recursion O(n) | Iterative O(n)
 * Space: Queue O(n)     | Recursion O(n) stack | Iterative O(1)
 *
 * Interview path: queue → recursion → iterative O(1) space.
 * Result: With hint
 * Date  : 18 Dec 2026
 */

//class Solution {
//    public int findTheWinner(int n, int k) {
//        if (n == 1) {
//            return 1;
//        }
//
//        return (findTheWinner(n - 1, k) + k - 1) % n + 1;
//    }
//}
//public int findTheWinner(int n, int k) {
//    int winner = 0;
//    for(int i=2; i<=n; i++){
//        winner = (winner + k) % i;
//    }
//    return winner + 1;
//}

import java.util.*;

public class FindTheCircularWinner {
    public int findTheWinner(int n, int k) {
        Queue<Integer> queue = new LinkedList<>();
        for(int i=1; i<=n; i++){
            queue.offer(i);
        }

        while(queue.size() > 1){
            for(int i=1; i<k; i++){
                int x = queue.poll();
                queue.offer(x);
            }
            queue.poll();
        }

        return queue.poll();
    }
}
