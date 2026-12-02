package com.leetcode.lc338;

import java.util.Arrays;

/*
338. Counting Bits

Given an integer n, return an array ans of length n + 1 such that for each i (0 <= i <= n), ans[i] is the number of 1's in the binary representation of i.



Example 1:

Input: n = 2
Output: [0,1,1]
Explanation:
0 --> 0
1 --> 1
2 --> 10

Example 2:

Input: n = 5
Output: [0,1,1,2,1,2]
Explanation:
0 --> 0
1 --> 1
2 --> 10
3 --> 11
4 --> 100
5 --> 101



Constraints:

    0 <= n <= 105



Follow up:

    It is very easy to come up with a solution with a runtime of O(n log n). Can you do it in linear time O(n) and possibly in a single pass?
    Can you do it without using any built-in function (i.e., like __builtin_popcount in C++)?
 */
public class Solution {

    public static void main(String[] args) {
        var solution = new Solution();
        System.out.println(Arrays.toString(solution.countBits(2)));
        System.out.println(Arrays.toString(solution.countBits2(2)));
        System.out.println();
        System.out.println(Arrays.toString(solution.countBits(5)));
        System.out.println(Arrays.toString(solution.countBits2(5)));
    }

    public int[] countBits(int n) {
        int[] result = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            result[i] = countBitForN(i);
        }
        return result;
    }

    private static int countBitForN(int n) {
        int counter = 0;
        while (n > 0) {
            counter += n % 2;
            n = n / 2;
        }
        return counter;
    }

    public int[] countBits2(int n) {
        var result = new int[n + 1];
        var powerOf2 = 2;
        result[0] = 0;
        for (var i = 1; i <= n; i++) {
            if (i % 2 == 1)
                result[i] = result[i - 1] + 1;
            else if (i == powerOf2) {
                result[i] = 1;
                powerOf2 *= 2;
            } else if (i % 4 == 0)
                result[i] = result[i - 1] - countEnd1s(i - 1) + 1;
            else
                result[i] = result[i - 1];
        }
        return result;
    }

    private int countEnd1s(int n) {
        var result = 0;
        while (n % 2 != 0) {
            result++;
            n = n >> 1;
        }
        return result;
    }
}
