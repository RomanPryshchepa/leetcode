package com.leetcode.lc3602;

/*
3602. Hexadecimal and Hexatrigesimal Conversion

You are given an integer n.

Return the concatenation of the hexadecimal representation of n2 and the hexatrigesimal representation of n3.

A hexadecimal number is defined as a base-16 numeral system that uses the digits 0 – 9 and the uppercase letters A - F to represent values from 0 to 15.

A hexatrigesimal number is defined as a base-36 numeral system that uses the digits 0 – 9 and the uppercase letters A - Z to represent values from 0 to 35.



Example 1:

Input: n = 13

Output: "A91P1"

Explanation:

    n2 = 13 * 13 = 169. In hexadecimal, it converts to (10 * 16) + 9 = 169, which corresponds to "A9".
    n3 = 13 * 13 * 13 = 2197. In hexatrigesimal, it converts to (1 * 362) + (25 * 36) + 1 = 2197, which corresponds to "1P1".
    Concatenating both results gives "A9" + "1P1" = "A91P1".

Example 2:

Input: n = 36

Output: "5101000"

Explanation:

    n2 = 36 * 36 = 1296. In hexadecimal, it converts to (5 * 162) + (1 * 16) + 0 = 1296, which corresponds to "510".
    n3 = 36 * 36 * 36 = 46656. In hexatrigesimal, it converts to (1 * 363) + (0 * 362) + (0 * 36) + 0 = 46656, which corresponds to "1000".
    Concatenating both results gives "510" + "1000" = "5101000".



Constraints:

    1 <= n <= 1000
 */
public class Solution {
    public static void main(String[] args) {
        var solution = new Solution();
        System.out.println(solution.concatHex36(13));
        System.out.println(solution.concatHex36(36));
    }

    private final char[] abc;

    public Solution() {
        abc = new char[26];
        for (var i = 0; i < abc.length; i++)
            abc[i] = (char)('A' + i);
    }

    public String concatHex36(int n) {
        return toXmal(n * n, 16) + toXmal(n * n * n, 36);
    }

    private String toXmal(int n, int x) {
        var result = new StringBuilder();
        var mod = 0;
        while (n > 0) {
            mod = n % x;
            if (mod < 10)
                result.append(mod);
            else
                result.append(abc[mod - 10]);
            n /= x;
        }
        return result.reverse().toString();
    }
}
