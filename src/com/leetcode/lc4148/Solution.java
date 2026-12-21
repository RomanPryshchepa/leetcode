package com.leetcode.lc4148;

/*
4148. Total Character Score

You are given two strings word and chars, and an integer array limits of the same length as chars.

For each index i, the first limits[i] occurrences of chars[i] in word each earn 1 point.

Any further occurrences of chars[i] earn 0 points. Characters of word that are not in chars also earn 0 points.

Return the total score of word, which is the sum of the points earned by all its characters.



Example 1:

Input: word = "aabbc", chars = "abc", limits = [2,1,3]

Output: 4

Explanation:

    Both occurrences of 'a' earn 1 point each.
    The first occurrence of 'b' earns 1 point, and the second earns 0 points.
    The only occurrence of 'c' earns 1 point.

Therefore, the total score is 2 + 1 + 1 = 4.

Example 2:

Input: word = "aba", chars = "abc", limits = [1,2,5]

Output: 2

Explanation:

    The first occurrence of 'a' earns 1 point, and the second earns 0 points.
    The only occurrence of 'b' earns 1 point.
    'c' does not appear in word, so it earns 0 points.

Therefore, the total score is 1 + 1 + 0 = 2.

Example 3:

Input: word = "leetcode", chars = "etc", limits = [2,1,2]

Output: 4

Explanation:

    The first 2 occurrences of 'e' earn 1 point each, and the third earns 0 points.
    The only occurrence of 't' earns 1 point.
    The only occurrence of 'c' earns 1 point.
    The remaining characters ('l', 'o', 'd') are not in chars, so they earn 0 points.

Therefore, the total score is 2 + 1 + 1 = 4.



Constraints:

    1 <= word.length <= 100
    1 <= chars.length == limits.length <= 26
    1 <= limits[i] <= 100
    word and chars consist of lowercase English letters.
    All characters in chars are unique.
 */
public class Solution {
    public static void main(String[] args) {
        var solution = new Solution();
        System.out.println(solution.calculateScore("aabbc", "abc", new int[]{2, 1, 3}));
        System.out.println(solution.calculateScore("aba", "abc", new int[]{1, 2, 5}));
        System.out.println(solution.calculateScore("leetcode", "etc", new int[]{2, 1, 2}));
    }

    public int calculateScore(String word, String chars, int[] limits) {
        var charLimits = new int[26];
        for (var i = 0; i < chars.length(); i++)
            charLimits[chars.charAt(i) - 'a'] = limits[i];
        var result = 0;
        for (var ch : word.toCharArray())
            if (charLimits[ch - 'a'] > 0) {
                result++;
                charLimits[ch - 'a']--;
            }
        return result;
    }
}
