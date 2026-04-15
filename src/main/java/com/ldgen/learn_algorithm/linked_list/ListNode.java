package com.ldgen.learn_algorithm.linked_list;

public class ListNode {
    int val; //当前阶段保存的数据值
    ListNode next; //下一个节点

    public ListNode() {
    }

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
