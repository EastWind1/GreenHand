package com.greenhand.leetcode;

import lombok.extern.slf4j.Slf4j;

import java.util.*;

@Slf4j
class Solution {
    public int[][] minAbsDiff(int[][] grid, int k) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] res = new int[n - k + 1][m - k + 1];
        if (k == 1) {
            return res;
        }

        for (int i = 0; i <= n - k ; i++) {
            for (int j = 0; j <= m - k; j++) {
                int[] content = new int[k * k];
                for (int l = i; l < i + k; l++) {
                    for (int o = j; o < j + k; o++) {
                        content[(l - i)* k + o - j] = grid[l][o];
                    }
                }
                Arrays.sort(content);
                for (int l = 1; l < content.length; l++) {
                    if (content[l] == content[l - 1]) {
                        continue;
                    }
                    int diff = content[l] - content[l - 1];
                    if (res[i][j] == 0 || diff < res[i][j]) {
                        res[i][j] = diff;
                    }
                }
            }
        }
        return res;
    }
}