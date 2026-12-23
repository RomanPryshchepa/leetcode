package com.leetcode.lc2094;

import java.util.Arrays;
import java.util.TreeSet;

/*
2094. Finding 3-Digit Even Numbers
Solved
Easy
Topics
premium lock iconCompanies
Hint

You are given an integer array digits, where each element is a digit. The array may contain duplicates.

You need to find all the unique integers that follow the given requirements:

    The integer consists of the concatenation of three elements from digits in any arbitrary order.
    The integer does not have leading zeros.
    The integer is even.

For example, if the given digits were [1, 2, 3], integers 132 and 312 follow the requirements.

Return a sorted array of the unique integers.



Example 1:

Input: digits = [2,1,3,0]
Output: [102,120,130,132,210,230,302,310,312,320]
Explanation: All the possible integers that follow the requirements are in the output array.
Notice that there are no odd integers or integers with leading zeros.

Example 2:

Input: digits = [2,2,8,8,2]
Output: [222,228,282,288,822,828,882]
Explanation: The same digit can be used as many times as it appears in digits.
In this example, the digit 8 is used twice each time in 288, 828, and 882.

Example 3:

Input: digits = [3,7,5]
Output: []
Explanation: No even integers can be formed using the given digits.



Constraints:

    3 <= digits.length <= 100
    0 <= digits[i] <= 9
 */
public class Solution {
    public static void main(String[] args) {
        var solution = new Solution();
        System.out.println(Arrays.toString(solution.findEvenNumbers(new int[]{2, 1, 3, 0})));
        System.out.println(Arrays.toString(solution.findEvenNumbers(new int[]{2, 2, 8, 8, 2})));
        System.out.println(Arrays.toString(solution.findEvenNumbers(new int[]{3, 7, 5})));
    }

    public int[] findEvenNumbers(int[] digits) {
        var resultSet = new TreeSet<Integer>();
        for (var i = 0; i < digits.length; i++) {
            if (digits[i] == 0) continue;
            for (var j = 0; j < digits.length; j++) {
                if (j == i) continue;
                for (var k = 0; k < digits.length; k++) {
                    if (k == i || k == j || digits[k] % 2 == 1) continue;
                    resultSet.add(digits[i] * 100 + digits[j] * 10 + digits[k]);
                }
            }
        }
        var result = new int[resultSet.size()];
        var i = 0;
        for (var number : resultSet)
            result[i++] = number;
        return result;
    }
}
