package com.leetcode.lc190;

/*
190. Reverse Bits

Reverse bits of a given 32 bits signed integer.



Example 1:

Input: n = 43261596

Output: 964176192

Explanation:
Integer	Binary
43261596	00000010100101000001111010011100
964176192	00111001011110000010100101000000

Example 2:

Input: n = 2147483644

Output: 1073741822

Explanation:
Integer	Binary
2147483644	01111111111111111111111111111100
1073741822	00111111111111111111111111111110



Constraints:

    0 <= n <= 231 - 2
    n is even.



Follow up: If this function is called many times, how would you optimize it?
 */
public class Solution {
    public static void main(String[] args) {
        var solution = new Solution();
        System.out.println(solution.reverseBits(43261596));
        System.out.println(solution.reverseBits(2147483644));
    }

    public int reverseBits(int n) {
        return bitArrayToNumber(reverseArray(numberToBitArray(n)));
    }

    private int[] numberToBitArray(int num) {
        var result = new int[32];
        var i = result.length - 1;
        while (num > 0) {
            result[i--] = num % 2;
            num /= 2;
        }
        return result;
    }

    private int[] reverseArray(int[] arr) {
        for (var i = 0; i < arr.length / 2; i++) {
            if (arr[i] != arr[arr.length - 1 - i]) {
                arr[i] += arr[arr.length - 1 - i];
                arr[arr.length - 1 - i] = arr[i] - arr[arr.length - 1 - i];
                arr[i] -= arr[arr.length - 1 - i];
            }
        }
        return arr;
    }

    private int bitArrayToNumber(int[] arr) {
        var powerOf2 = 1;
        var result = 0;
        for (var i = arr.length - 1; i >= 0; i--) {
            result += arr[i] * powerOf2;
            powerOf2 *= 2;
        }
        return result;
    }
}
