package recursion_backtracking;

/**
 * Problem   : Sort a Stack using recursion (GFG)
 * Difficulty: Medium
 * Pattern   : Recursion — the call stack as hidden storage (insertion-sort style)
 *
 * Key idea:
 *   - sort(st): pop x, sort(st) (trust it), insertSorted(st, x).
 *   - insertSorted(st, x): if empty OR top <= x → push x, done;
 *     else pop y (bigger than x), insertSorted(st, x), push y back.
 *   - Result: largest on top.
 *   - Same as Reverse a Stack; only the stopping condition changes
 *     (stop at the first element <= x instead of digging to the bottom).
 *
 * Time : O(n^2). n inserts, each digs through up to n elements (insertion sort).
 * Space: O(n). Recursion depth.
 *
 * Mistake: returned without pushing x when the right spot was found.
 * Result : With hint (written on my own, one bug fixed)
 * Date   : 18 Dec 2026
 */

import java.util.*;

public class SortAStack {
    public void sortStack(Stack<Integer> st) {
        // code here
        if(st.isEmpty()){
            return;
        }
        int x = st.pop();
        sortStack(st);
        insertAtSortedOrder(st, x);
    }

    private void insertAtSortedOrder(Stack<Integer> st, int x){
        if(st.isEmpty() || st.peek() <= x){
            st.push(x);
            return;
        }

        int y = st.pop();
        insertAtSortedOrder(st, x);
        st.push(y);
    }
}
