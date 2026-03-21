package com.greenhand.leetcode;

public class ArrayTool {
    /**
     * 解析一维数组字符串
     * 字符串必须形如 [1,2,3]
     * 允许多维
     *
     * @param s 字符串
     * @param n 数据长度
     * @return 解析结果
     */
    public static int[] parseInt1D(String s, int n) {
        return (int[]) parseInt(s, n);
    }

    /**
     * 解析二维数组字符串
     * 字符串必须形如 [[1,2,3],[4,5,6]]
     * 允许多维
     *
     * @param s  字符串
     * @param n1 数据长度
     * @param n2 二维数据长度
     * @return 解析结果
     */
    public static int[][] parseInt2D(String s, int n1, int n2) {
        Object[] arr = (Object[]) parseInt(s, n1, n2);
        int[][] res = new int[n1][];
        for (int i = 0; i < n1; i++) {
            res[i] = (int[]) arr[i];
        }
        return res;
    }

    /**
     * 解析三维数组字符串
     * 字符串必须形如 [[[1,2,3],[4,5,6]],[[1,2,3],[4,5,6]]]
     * 允许多维
     *
     * @param s  字符串
     * @param n1 数据长度
     * @param n2 二维数据长度
     * @param n3 三维数据长度
     * @return 解析结果
     */
    public static int[][][] parseInt3D(String s, int n1, int n2, int n3) {
        Object[] arr = (Object[]) parseInt(s, n1, n2, n3);
        int[][][] res = new int[n1][][];
        for (int i = 0; i < n1; i++) {
            Object[] arr2 = (Object[]) arr[i];
            res[i] = new int[n2][];
            for (int j = 0; j < n2; j++) {
                res[i][j] = (int[]) arr2[j];
            }
        }
        return res;
    }

    private static Object parseInt(String s, int... n) {
        if (s.isEmpty() || s.charAt(0) != '[' || s.charAt(s.length() - 1) != ']') {
            throw new RuntimeException("输入的字符串不合法");
        }
        if (n.length > 3) {
            throw new RuntimeException("仅支持1-3维数组");
        }
        try {
            return parseInt(s, n, 1, 0).res;
        } catch (IndexOutOfBoundsException e) {
            throw new RuntimeException("输入的字符串或维度不合法");
        }
    }

    private static DFSResult parseInt(String s, int[] ns, int l, int layer) {
        int dim = ns[layer];
        Object res;
        int index = 0;
        if (layer + 1 < ns.length) {
            Object[] arr = new Object[dim];
            res = arr;
            while (l < s.length()) {
                switch (s.charAt(l)) {
                    case ',' -> {
                        index++;
                        l++;
                    }
                    case '[' -> {
                        DFSResult r = parseInt(s, ns, l + 1, layer + 1);
                        arr[index] = r.res;
                        l = r.endIndex + 1;
                    }
                    case ']' -> {
                        return new DFSResult(res, l);
                    }
                    case ' ' -> {
                        l++;
                    }
                    default -> l++;
                }
            }
        } else {
            int[] arr = new int[dim];
            res = arr;
            while (l < s.length()) {
                switch (s.charAt(l)) {
                    case ',' -> {
                        index++;
                        l++;
                    }
                    case ']' -> {
                        return new DFSResult(res, l);
                    }
                    case ' ' -> {
                        l++;
                    }
                    default -> {
                        arr[index] = arr[index] * 10 + s.charAt(l) - '0';
                        l++;
                    }
                }
            }
        }
        return new DFSResult(res, l);
    }

    private record DFSResult(Object res, int endIndex) {
    }
}
