package com.leetcode.lc3483;

import java.util.Arrays;

/*
3483. Unique 3-Digit Even Numbers

You are given an array of digits called digits. Your task is to determine the number of distinct three-digit even numbers that can be formed using these digits.

Note: Each copy of a digit can only be used once per number, and there may not be leading zeros.



Example 1:

Input: digits = [1,2,3,4]

Output: 12

Explanation: The 12 distinct 3-digit even numbers that can be formed are 124, 132, 134, 142, 214, 234, 312, 314, 324, 342, 412, and 432. Note that 222 cannot be formed because there is only 1 copy of the digit 2.

Example 2:

Input: digits = [0,2,2]

Output: 2

Explanation: The only 3-digit even numbers that can be formed are 202 and 220. Note that the digit 2 can be used twice because it appears twice in the array.

Example 3:

Input: digits = [6,6,6]

Output: 1

Explanation: Only 666 can be formed.

Example 4:

Input: digits = [1,3,5]

Output: 0

Explanation: No even 3-digit numbers can be formed.



Constraints:

    3 <= digits.length <= 10
    0 <= digits[i] <= 9
 */
public class Solution {
    public static void main(String[] args) {
        var solution = new Solution();
        System.out.println(solution.totalNumbers(new int[] {1,2,3,4}));
        System.out.println(solution.totalNumbers(new int[] {0,2,2}));
        System.out.println(solution.totalNumbers(new int[] {6,6,6}));
        System.out.println(solution.totalNumbers(new int[] {1,3,5}));
    }

    public int totalNumbers(int[] digits) {
        var digitsArr = new int[10];
        for (var digit : digits)
            digitsArr[digit]++;
        var numberArr = new int[10];
        var result = 0;
        for (var i = 1; i <= 9; i++)
            for (var j = 0; j <= 9; j++)
                for (var k = 0; k <= 8; k += 2) {
                    numberArr[i]++;
                    numberArr[j]++;
                    numberArr[k]++;
                    if (isNumberFromDigits(numberArr, digitsArr))
                        result++;
                    Arrays.fill(numberArr, 0);
                }
        return result;
    }

    private boolean isNumberFromDigits(int[] numberArr, int[] digitsArr) {
        for (var i = 0; i < numberArr.length; i++)
            if (numberArr[i] > digitsArr[i])
                return false;
        return true;
    }
}
