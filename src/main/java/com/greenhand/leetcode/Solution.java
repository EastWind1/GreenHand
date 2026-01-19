package com.greenhand.leetcode;

import java.util.*;

class Solution {
    public int maxSideLength(int[][] mat, int threshold) {
        int n = mat.length;
        int m = mat[0].length;
        int[][] sum = new int[n + 1][m + 1];
        int res = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (res == 0 && mat[i][j] <= threshold) {
                    res = 1;
                }
                sum[i + 1][j + 1] = sum[i + 1][j] + sum[i][j + 1] - sum[i][j] + mat[i][j];
                for (int k = Math.min(i + 1, j + 1); k >= Math.max(res, 2) ; k--) {
                    if (check(sum, threshold, i, j, k)) {
                        res = k;
                        break;
                    }
                }
            }
        }


        return res;
    }
    private boolean check(int[][] sum, int target, int r, int c, int k) {
        return sum[r + 1][c + 1] - sum[r- k + 1][c +1] - sum[r +1][c - k +1] + sum[r - k +1][c - k + 1] <= target;
    }
}