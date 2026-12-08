package com.greenhand.leetcode;

import lombok.extern.slf4j.Slf4j;

@Slf4j
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for (int i = n - 1; i >= 0; i--) {
            sum += nums[i];
        }
        long ps = 0;
        int res = -1;
        long diff = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            ps += nums[i];
            long rave = i + 1 < n ? (sum - ps) / (n - i - 1) : 0;
            long curDiff = Math.abs(ps / (i + 1) - rave);
            if (curDiff < diff) {
                res = i;
                diff = curDiff;
            }
        }
        return res;
    }
}