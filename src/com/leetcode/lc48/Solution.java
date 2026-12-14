package com.leetcode.lc48;

import java.util.Arrays;

/*
48. Rotate Image

You are given an n x n 2D matrix representing an image, rotate the image by 90 degrees (clockwise).

You have to rotate the image in-place, which means you have to modify the input 2D matrix directly. DO NOT allocate another 2D matrix and do the rotation.



Example 1:

Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
Output: [[7,4,1],[8,5,2],[9,6,3]]

Example 2:

Input: matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
Output: [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]



Constraints:

    n == matrix.length == matrix[i].length
    1 <= n <= 20
    -1000 <= matrix[i][j] <= 1000
 */
public class Solution {
    public static void main(String[] args) {
        var solution = new Solution();
        var matrix = new int[][] {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(Arrays.deepToString(matrix));
        solution.rotate(matrix);
        System.out.println(Arrays.deepToString(matrix));
        System.out.println();
        matrix = new int[][] {{5,1,9,11},{2,4,8,10},{13,3,6,7},{15,14,12,16}};
        System.out.println(Arrays.deepToString(matrix));
        solution.rotate(matrix);
        System.out.println(Arrays.deepToString(matrix));
        System.out.println();
        matrix = new int[][] {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(Arrays.deepToString(matrix));
        solution.rotate2(matrix);
        System.out.println(Arrays.deepToString(matrix));
        System.out.println();
        matrix = new int[][] {{5,1,9,11},{2,4,8,10},{13,3,6,7},{15,14,12,16}};
        System.out.println(Arrays.deepToString(matrix));
        solution.rotate2(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }

    public void rotate(int[][] matrix) {
        if (matrix.length == 1)
            return;
        var tmp = 0;
        for (var arr : matrix) {
            for (var i = 0; i < arr.length / 2; i++) {
                tmp = arr[i];
                arr[i] = arr[arr.length - 1 - i];
                arr[arr.length - 1 - i] = tmp;
            }
        }
        for (var i = 0; i < matrix.length - 1; i++) {
            for (var j = 0; j < matrix.length - 1 - i; j++) {
                tmp = matrix[i][j];
                matrix[i][j] = matrix[matrix.length - 1 - j][matrix.length - 1 - i];
                matrix[matrix.length - 1 - j][matrix.length - 1 - i] = tmp;
            }
        }
    }

    public void rotate2(int[][] matrix) {
        for (var j = 0; j < matrix[0].length; j++) {
            for (var i = 0; i < matrix.length / 2; i++) {
                matrix[i][j] += matrix[matrix.length - i - 1][j];
                matrix[matrix.length - i - 1][j] = matrix[i][j] - matrix[matrix.length - i - 1][j];
                matrix[i][j] -= matrix[matrix.length - i - 1][j];
            }
        }
        for (var i = 1; i < matrix.length; i++) {
            for (var j = 0; j < i; j++) {
                matrix[i][j] += matrix[j][i];
                matrix[j][i] = matrix[i][j] - matrix[j][i];
                matrix[i][j] -= matrix[j][i];
            }
        }
    }
}