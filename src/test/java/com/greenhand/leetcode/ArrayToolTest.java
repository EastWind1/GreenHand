package com.greenhand.leetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayToolTest extends ArrayTool {
    @Test
    void parseInt() {
        Object[] res = parseInt2D("[[1,2],[2,3],[3,4]]", 3, 2);
        assertEquals(1, ((Object[]) res[0])[0]);
        assertEquals(4, ((Object[]) res[2])[1]);

    }
}