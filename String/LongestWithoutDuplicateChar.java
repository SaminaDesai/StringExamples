/*Q31. Given a string s, find the length of the longest without duplicate characters.
Example 1:
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

Example 2:
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

Example 3:
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.

Notice that the answer must be a substring, "pwke" is a subsequence and not a substring. 

Constraints:
0 <= s.length <= 5 * 104
s consists of English letters, digits, symbols and spaces.*/

public class LongestWithoutDuplicateChar {
    public static void main(String[] args) {
        String s = "abcabcbb";

        int n = s.length();
        int maxLen = 0;
        int start = 0;

        int[] lastIndex = new int[256]; // ASCII characters
        for (int i = 0; i < 256; i++) {
            lastIndex[i] = -1; // Initialize
        }

        for (int end = 0; end < n; end++) {
            char c = s.charAt(end);

            // If character seen before, move start
            if (lastIndex[c] >= start) {
                start = lastIndex[c] + 1;
            }

            // Update last index of character
            lastIndex[c] = end;

            // Update max length
            int len = end - start + 1;
            if (len > maxLen) {
                maxLen = len;
            }
        }

        System.out.println(maxLen);
    }
}
