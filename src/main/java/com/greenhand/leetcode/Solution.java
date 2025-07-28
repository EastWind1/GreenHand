package com.greenhand.leetcode;

import java.util.*;

class Solution {
    public long minimumCost(String source, String target, char[] original, char[] changed, int[] cost) {
        long[][] dist = new long[26][26];
        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < 26; j++) {
                if (i != j) {
                    dist[i][j] = -1;
                }
            }
        }
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < original.length; i++) {
            int a = original[i] - 'a';
            int b = changed[i] - 'a';
            if (dist[a][b] == -1 || dist[a][b] > cost[i]) {
                dist[a][b] = cost[i];
            }
        }

        for (int k = 0; k < 26; k++) {
            for (int i = 0; i < 26; i++) {
                for (int j = 0; j < 26; j++) {
                    if (i != j && dist[i][k] != -1 && dist[k][j] != -1) {
                        if (dist[i][j] == -1 || dist[i][j] > dist[i][k] + dist[k][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                        }
                    }
                }
            }
        }

        long res = 0;
        for (int i = 0; i < source.length(); i++) {
            int a = source.charAt(i) - 'a';
            int b = target.charAt(i) - 'a';
            if (dist[a][b] == -1) {
                return -1;
            }
            res += dist[a][b];
        }
        return res;
    }
}