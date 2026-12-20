package two_pointers;

/**
 * Problem   : 151. Reverse Words in a String
 * Link      : https://leetcode.com/problems/reverse-words-in-a-string/
 * Difficulty: Medium
 * Pattern   : Two pointers — scan from the end, word by word
 *
 * RECIPE: skip → mark → walk → append
 *   1. skip spaces
 *   2. mark where the word ends
 *   3. walk left to where it starts
 *   4. append (add ' ' first only if the builder isn't empty)
 *
 * My version (char by char, right to left):
 *   - c == ' '                                → end = i
 *   - c != ' ' && (i == 0 || s[i-1] == ' ')   → a word starts here: append s[i..end)
 *   - one rule handles leading, trailing and repeated spaces
 *
 * Time : O(n). Each char visited once.
 * Space: O(n). StringBuilder for the output.
 *
 * Mistakes:
 *   - started i at length (out of bounds) → must be length - 1
 *   - never decremented i → infinite loop
 *   - treated a space as a word start → check the char itself isn't a space
 *
 * Follow-up: in place = reverse the whole char[], reverse each word, compact spaces.
 * Result: With hint
 * Date  : 20 Dec 2026
 */

public class ReverseWordsInAString {
    public static String reverseWords(String sentence) {
        StringBuilder reversedString = new StringBuilder();
        int i=sentence.length() - 1;
        int end = sentence.length();
        while(i >= 0){
            if(sentence.charAt(i) == ' '){
                end = i;
            }else if(i == 0 || sentence.charAt(i - 1) == ' '){
                if(reversedString.length() > 0){
                    reversedString.append(' ');
                }
                reversedString.append(sentence.substring(i, end));
            }
            i--;
        }
        return reversedString.toString();
    }
}
