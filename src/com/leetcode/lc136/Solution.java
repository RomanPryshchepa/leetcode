package com.leetcode.lc136;

import java.util.HashSet;
import java.util.Set;

/*
136. Single Number

Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.

You must implement a solution with a linear runtime complexity and use only constant extra space.



Example 1:

Input: nums = [2,2,1]
Output: 1

Example 2:

Input: nums = [4,1,2,1,2]
Output: 4

Example 3:

Input: nums = [1]
Output: 1



Constraints:

    1 <= nums.length <= 3 * 104
    -3 * 104 <= nums[i] <= 3 * 104
    Each element in the array appears twice except for one element which appears only once.

 */
public class Solution {

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums;

        nums = new int[]{2, 2, 1};
        System.out.println(solution.singleNumber(nums)); // 1
        System.out.println(solution.singleNumber2(nums)); // 1
        System.out.println(solution.singleNumber3(nums)); // 1
        System.out.println();
        nums = new int[]{4, 1, 2, 1, 2};
        System.out.println(solution.singleNumber(nums)); // 4
        System.out.println(solution.singleNumber2(nums)); // 4
        System.out.println(solution.singleNumber3(nums)); // 4
        System.out.println();
        nums = new int[]{1};
        System.out.println(solution.singleNumber(nums)); // 1
        System.out.println(solution.singleNumber2(nums)); // 1
        System.out.println(solution.singleNumber3(nums)); // 1
    }

    public int singleNumber(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        int sum = 0;
        Set<Integer> numsSet = new HashSet<>();
        for (int num : nums) {
            if (numsSet.add(num)) {
                sum += num;
            } else {
                sum -= num;
            }
        }
        return sum;
    }

    public int singleNumber2(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        int res = nums[0];
        for (int i = 1; i < nums.length; i++) {
            res ^= nums[i];
        }
        return res;
    }

    public int singleNumber3(int[] nums) {
        var result = 0;
        for (var num : nums)
            result ^= num;
        return result;
    }
}
