package recursion_backtracking;

/**
 * Problem   : Reverse a Stack using recursion (GFG)
 * Difficulty: Medium
 * Pattern   : Recursion — the call stack as hidden storage
 *
 * Key idea:
 *   - reverse(st): pop x, reverse(st) (trust it), insertAtBottom(st, x).
 *   - insertAtBottom(st, x): empty → push x;
 *     else pop y, insertAtBottom(st, x), push y back.
 *   - No extra stack/array: each waiting call holds one popped value.
 *
 * Why two recursions?
 *   - Plain push(x) after reverse(st) just rebuilds the ORIGINAL stack.
 *   - reverse decides the ORDER elements come back; insertAtBottom decides the
 *     PLACE (under everything already rebuilt), which needs digging → 2nd recursion.
 *
 * Time : O(n^2). n insertAtBottom calls, each digs through up to n elements.
 * Space: O(n). Recursion depth (hidden in the call stack, still counts).
 *
 * Next: Sort a Stack = same code, insert x at its SORTED position instead of the bottom.
 * Result: With hint
 * Date  : 18 Dec 2026
 */

import java.util.*;

public class ReverseAStack {
    public void reverseStack(Stack<Integer> st) {
        // code here
        if(st.isEmpty()){
            return;
        }
        int x = st.pop();
        reverseStack(st);
        insertAtBottom(st, x);
    }

    private void insertAtBottom(Stack<Integer> st, int x){
        if(st.isEmpty()){
            st.push(x);
            return;
        }
        int y = st.pop();
        insertAtBottom(st, x);
        st.push(y);
    }
}
