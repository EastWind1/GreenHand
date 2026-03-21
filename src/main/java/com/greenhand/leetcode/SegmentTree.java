package com.greenhand.leetcode;

/**
 * 线段树
 */
public class SegmentTree {
    private class Node {
        /**
         * 左边界
         */
        public int l;
        /**
         * 右边界
         */
        public int r;
        /**
         * 节点值
         */
        public int val;
        /**
         * 懒标志值
         */
        public int lazy;
        /**
         * 左子节点
         */
        public Node left;
        /**
         * 右子节点
         */
        public Node right;
        public Node(int l, int r) {
            this.l = l;
            this.r = r;
        }
    }

    private final Node root;

    /**
     * 用范围初始化线段树
     * @param l 左边界
     * @param r 右边界
     */
    public SegmentTree(int l, int r) {
        root = new Node(l, r);
        root.l = l;
        root.r = r;
    }

    /**
     * 向上更新
     * @param node 节点
     */
    private void pushUp(Node node) {
        node.val = node.left.val + node.right.val;
    }

    private void pushDown(Node node) {
        int mid = node.l + (node.r - node.l) / 2;
        if (node.left == null) {
            node.left = new Node(node.l, mid);
        }
        if (node.right == null) {
            node.right = new Node(mid + 1, node.r);
        }
        if (node.lazy == 0) {
            return;
        }
        int lc = node.left.r - node.left.l + 1;
        int rc = node.right.r - node.right.l + 1;
        node.left.val += node.lazy * lc;
        node.left.lazy += node.lazy;
        node.right.val += node.lazy * rc;
        node.right.lazy += node.lazy;

        node.lazy = 0;
    }

    private int query(Node node, int l, int r) {
        if (l <= node.l && node.r <= r) {
            return node.val;
        }

        pushDown(node);
        int mid = node.l + (node.r - node.l) / 2;
        int res = 0;
        if (l <= mid) {
            res += query(node.left, l, r);
        }
        if (mid < r) {
            res += query(node.right, l, r);
        }

        return res;
    }
    private void update(Node node, int l, int r, int val) {
        if (l <= node.l && node.r <= r) {
            node.val += (node.r - node.l + 1) * val;
            node.lazy += val;
            return;
        }
        pushDown(node);
        int mid = node.l + (node.r - node.l) / 2;

        if (l <= mid) {
            update(node.left, l, r, val);
        }
        if (mid < r) {
            update(node.right, l, r, val);
        }
        pushUp(node);
    }
    public int query(int l, int r) {
        return query(root, l, r);
    }
    public void update(int l, int r, int val) {
        update(root, l, r, val);
    }
}
