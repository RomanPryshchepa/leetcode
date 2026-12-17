package com.leetcode.lc202;

import java.util.HashSet;

/*
202. Happy Number

Write an algorithm to determine if a number n is happy.

A happy number is a number defined by the following process:

    Starting with any positive integer, replace the number by the sum of the squares of its digits.
    Repeat the process until the number equals 1 (where it will stay), or it loops endlessly in a cycle which does not include 1.
    Those numbers for which this process ends in 1 are happy.

Return true if n is a happy number, and false if not.



Example 1:

Input: n = 19
Output: true
Explanation:
12 + 92 = 82
82 + 22 = 68
62 + 82 = 100
12 + 02 + 02 = 1

Example 2:

Input: n = 2
Output: false



Constraints:

    1 <= n <= 231 - 1
 */
public class Solution {

    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println(solution.isHappy(19));
        System.out.println(solution.isHappy2(19));
        System.out.println(solution.isHappy3(19));
        System.out.println(solution.isHappy4(19));
        System.out.println();

        System.out.println(solution.isHappy(2));
        System.out.println(solution.isHappy2(2));
        System.out.println(solution.isHappy3(2));
        System.out.println(solution.isHappy4(2));
    }

    public boolean isHappy(int n) {
        long newN = n;
        var set = new HashSet<Long>();
        while (newN <= Integer.MAX_VALUE) {
            newN = getSumSquaresDigits(newN);
            if (newN == 1) {
                return true;
            }
            if (!set.add(newN))
                return false;
        }
        return false;
    }

    public boolean isHappy2(int n) {
        var set = new HashSet<Integer>();
        while (n != 1 && set.add(n))
            n = getSquareDigitSum(n);
        return n == 1;
    }

    public boolean isHappy3(int n) {
        var slow = n;
        var fast = n;
        do {
            slow = getSquareDigitSum(slow);
            fast = getSquareDigitSum(getSquareDigitSum(fast));
        } while (slow != 1 && fast != 1 && slow != fast);
        return slow == 1 || fast == 1;
    }

    public boolean isHappy4(int n) {
        var sp = n;
        var fp = getSquareDigitSum(n);
        while (sp != fp) {
            sp = getSquareDigitSum(sp);
            fp = getSquareDigitSum(getSquareDigitSum(fp));
        }
        return sp == 1;
    }

    private int getSquareDigitSum(int n) {
        var sum = 0;
        while (n > 0) {
            sum += (n % 10) * (n % 10);
            n /= 10;
        }
        return sum;
    }

    private long getSumSquaresDigits(long n) {
        long sum = 0;
        while (n > 0) {
            sum += (n % 10) * (n % 10);
            n /= 10;
        }
        return sum;
    }
}
