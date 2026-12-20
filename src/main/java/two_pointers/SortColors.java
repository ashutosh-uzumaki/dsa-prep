package two_pointers;

/**
 * Problem   : 75. Sort Colors
 * Link      : https://leetcode.com/problems/sort-colors/
 * Difficulty: Medium
 * Pattern   : Two pointers — Dutch national flag (3-way partition)
 *
 * Zones kept at all times:
 *   [0 .. low-1]   = 0s
 *   [low .. mid-1] = 1s      (already checked)
 *   [mid .. high]  = unknown
 *   [high+1 .. ]   = 2s
 *
 * Key idea:
 *   - colors[mid] == 0 → swap(low, mid), low++, mid++
 *     (what comes from low is a checked 1, or the same element; never a 2,
 *      because mid throws every 2 right before passing it)
 *   - colors[mid] == 1 → mid++
 *   - colors[mid] == 2 → swap(mid, high), high-- ONLY
 *     (what comes from high is unchecked → re-check it, don't move mid)
 *   - Loop while mid <= high: stop exactly when the unknown zone is empty.
 *     (low <= mid is always true → would never stop; mid < high misses the last element)
 *
 * Time : O(n). Every step shrinks the unknown zone by 1.
 * Space: O(1). In place, one pass.
 *
 * Result: With hint (code mine; needed the "why")
 * Date  : 20 Dec 2026
 */

public class SortColors {
    public static int[] sortColors (int[] colors) {
        int low = 0;
        int mid = 0;
        int high = colors.length - 1;
        while(mid <= high){
            if(colors[mid] == 0){
                swap(low, mid, colors);
                low++;
                mid++;
            }else if(colors[mid] == 1){
                mid++;
            }else{
                swap(high, mid, colors);
                high--;
            }
        }
        return colors;
    }

    private static void swap(int x, int y, int[] colors){
        int temp = colors[x];
        colors[x] = colors[y];
        colors[y] = temp;
    }
}
