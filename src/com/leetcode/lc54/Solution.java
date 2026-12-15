package com.leetcode.lc54;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/*
54. Spiral Matrix

Given an m x n matrix, return all elements of the matrix in spiral order.



Example 1:

Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
Output: [1,2,3,6,9,8,7,4,5]

Example 2:

Input: matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
Output: [1,2,3,4,8,12,11,10,9,5,6,7]



Constraints:

    m == matrix.length
    n == matrix[i].length
    1 <= m, n <= 10
    -100 <= matrix[i][j] <= 100


 */
public class Solution {

    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println(solution.spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}})); // [1,2,3,6,9,8,7,4,5]
        System.out.println(solution.spiralOrder2(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}})); // [1,2,3,6,9,8,7,4,5]
        System.out.println();
        System.out.println(solution.spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}})); // [1,2,3,4,8,12,11,10,9,5,6,7]
        System.out.println(solution.spiralOrder2(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}})); // [1,2,3,4,8,12,11,10,9,5,6,7]
        System.out.println();
        System.out.println(solution.spiralOrder(new int[][]{{1, 2, 3}})); // [1,2,3]
        System.out.println(solution.spiralOrder2(new int[][]{{1, 2, 3}})); // [1,2,3]
        System.out.println();
        System.out.println(solution.spiralOrder(new int[][]{{1}, {2}, {3}})); // [1,2,3]
        System.out.println(solution.spiralOrder2(new int[][]{{1}, {2}, {3}})); // [1,2,3]
    }

    public List<Integer> spiralOrder(int[][] matrix) {
        int i = 0;
        int j = 0;
        int iS = i;
        int iF = matrix.length - 1;
        int jS = j;
        int jF = matrix[0].length - 1;
        List<Integer> list = new ArrayList<>();
        do {
            for (j = jS; j <= jF && list.size() < matrix.length * matrix[0].length; j++) {
                list.add(matrix[iS][j]);
            }
            iS++;
            for (i = iS; i <= iF && list.size() < matrix.length * matrix[0].length; i++) {
                list.add(matrix[i][jF]);
            }
            jF--;
            for (j = jF; j >= jS && list.size() < matrix.length * matrix[0].length; j--) {
                list.add(matrix[iF][j]);
            }
            iF--;
            for (i = iF; i >= iS && list.size() < matrix.length * matrix[0].length; i--) {
                list.add(matrix[i][jS]);
            }
            jS++;
        } while (list.size() < matrix.length * matrix[0].length);
        return list;
    }

    private char direction;
    private int i;
    private int j;

    public List<Integer> spiralOrder2(int[][] matrix) {
        i = 0;
        j = 0;
        direction = 'R';
        var n = matrix.length * matrix[0].length;
        var result = new LinkedList<Integer>();
        while (n > 0) {
            result.add(matrix[i][j]);
            n--;
            matrix[i][j] = 111;
            makeMove();
            while (n > 0 && ((i < 0) || (j < 0) || (i >= matrix.length) || (j >= matrix[0].length) || matrix[i][j] == 111)) {
                changeDirection();
                makeMove();
            }
        }
        return result;
    }

    private void changeDirection() {
        if (direction == 'R') {
            direction = 'D';
            j--;
        } else if (direction == 'D') {
            direction = 'L';
            i--;
        } else if (direction == 'L') {
            direction = 'U';
            j++;
        } else if (direction == 'U') {
            direction = 'R';
            i++;
        }
    }

    private void makeMove() {
        if (direction == 'R') j++;
        else if (direction == 'D') i++;
        else if (direction == 'L') j--;
        else if (direction == 'U') i--;
    }
}
