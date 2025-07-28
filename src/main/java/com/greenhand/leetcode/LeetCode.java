package com.greenhand.leetcode;

import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StopWatch;

import java.lang.reflect.Method;

/**
 * Leetcode测试类
 */
@Slf4j
public class LeetCode {
    public static void main(String[] args) throws Exception {
        Solution solution = new Solution();
        Method method = solution.getClass().getMethods()[0];
        StopWatch watch = new StopWatch();
        watch.start();
        Object result = method.invoke(solution,
                (Object) new int[] {8,2,5,7,7,2,10,3,6,2}

        );

        watch.stop();
        log.info(String.valueOf(result));
        log.info("cast {}ms", watch.getTotalTimeMillis());

    }
}
