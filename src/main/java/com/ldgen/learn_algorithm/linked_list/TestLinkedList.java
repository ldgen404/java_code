package com.ldgen.learn_algorithm.linked_list;

public class TestLinkedList {
    public static void main(String[] args) {
        //构建一个链表，把所有节点创建出来，然后链接
        ListNode listNode1 = new ListNode(2);
        ListNode listNode2 = new ListNode(5);
        ListNode listNode3 = new ListNode(3);
        ListNode listNode4 = new ListNode(17);

        listNode1.next = listNode2;
        listNode2.next = listNode3;
        listNode3.next = listNode4;
        listNode4.next = null;

        //遍历打印链表元素
        printList(listNode1);
    }

    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val + " ");
            current = current.next;
        }
        System.out.print("null");
        System.out.println();
    }
}
