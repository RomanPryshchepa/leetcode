package com.leetcode.lc191;

/*
191. Number of 1 Bits

Given a positive integer n, write a function that returns the number of set bits in its binary representation (also known as the Hamming weight).



Example 1:

Input: n = 11

Output: 3

Explanation:

The input binary string 1011 has a total of three set bits.

Example 2:

Input: n = 128

Output: 1

Explanation:

The input binary string 10000000 has a total of one set bit.

Example 3:

Input: n = 2147483645

Output: 30

Explanation:

The input binary string 1111111111111111111111111111101 has a total of thirty set bits.



Constraints:

    1 <= n <= 231 - 1


Follow up: If this function is called many times, how would you optimize it?
 */
public class Solution {
    public static void main(String[] args) {
        var solution = new Solution();
        System.out.println(solution.hammingWeight(11));
        System.out.println(solution.hammingWeight2(11));
        System.out.println();
        System.out.println(solution.hammingWeight(128));
        System.out.println(solution.hammingWeight2(128));
        System.out.println();
        System.out.println(solution.hammingWeight(2147483645));
        System.out.println(solution.hammingWeight2(2147483645));
    }

    public int hammingWeight(int n) {
        var counter = 0;
        while (n > 0) {
            counter += n % 2;
            n = n / 2;
        }
        return counter;
    }

    public int hammingWeight2(int n) {
        return Integer.bitCount(n);
    }
}
