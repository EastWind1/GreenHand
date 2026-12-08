package com.greenhand.leetcode;

import java.lang.reflect.Method;

import org.springframework.util.StopWatch;

import lombok.extern.slf4j.Slf4j;

/**
 * Leetcode测试类
 */
@Slf4j
public class LeetCode {
    static void main(String[] args) throws Exception {
        Solution solution = new Solution();
        Method method = solution.getClass().getMethods()[0];
        StopWatch watch = new StopWatch();
        watch.start();
        Object result = method.invoke(solution,
                (Object) new int[]{0,1,0}, new int[]{9,9,9}, new int[]{3,2}

        );
        watch.stop();
        log.info(String.valueOf(result));
        log.info("cast {}ms", watch.getTotalTimeMillis());

    }
}
