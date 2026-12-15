package recursion_backtracking.search_trees;

/*
 * 1079. Letter Tile Possibilities | Pattern: Backtracking (order matters, counting, duplicate tiles)
 * Link: https://leetcode.com/problems/letter-tile-possibilities/
 *
 * Invariant: order matters ("AB" != "BA") -> any unused tile can come next (loop from 0, not start)
 *            Count letters instead of tracking tiles: int[26] count
 *            for each letter c with count[c] > 0:
 *                count[c]--  ->  total += 1 + dfs()  ->  count[c]++
 *            "1" = the sequence just formed; dfs() = all its extensions (every node counts)
 *            Looping over LETTERS (not tiles) tries each letter once per level
 *            -> duplicates disappear; count[c] == 0 does the job of used[]
 *
 * Time:  O(n!)  -> worst case all tiles distinct: choices shrink n, n-1, ..., 1
 *                  (Permutations tree at every length), O(26) work per node
 *                  n <= 7 here, so 7! = 5040 is tiny
 * Space: O(n)   -> recursion depth n (one tile per level) + count[26]
 *
 * Mistakes I made:
 *  - Started the loop from start: order matters, so it must allow any unused tile next
 *  - Didn't know how to remove duplicates -> count letters, loop over 26 letters
 *  - Thought dfs() wasn't called again: it's inside the loop, total += 1 + dfs()
 *  - Needed the full code -> HARD REVISION on 16 Dec
 */

public class LetterTilePossiblity {
    public int numTilePossibilities(String tiles) {
        int[] count = new int[26];
        for(char c: tiles.toCharArray()){
            count[c - 'A']++;
        }

        return dfs(count);
    }

    private int dfs(int[] count){
        int total = 0;
        for(int c=0; c<26; c++){
            if(count[c] == 0){
                continue;
            }
            count[c]--;
            total += 1 + dfs(count);
            count[c]++;
        }
        return total;
    }
}
