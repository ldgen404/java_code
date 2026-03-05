package com.ldgen.learn_algorithm.linked_list;

/**
 * 删除链表的倒数第N个节点
 * #19
 */
public class RemoveNthNodeFromEnd {

    /**
     * todo:删除链表的倒数第N个节点 不是很会
     *
     * @param head
     * @param n
     * @return
     */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        //1.遍历链表，得到长度l
        int l = getLength(head);

        // 2. 从前到后继续遍历，找到正数第l-n+1个元素
        // 定义一个哨兵节点，next指向头节点
        ListNode sentinel = new ListNode(-1, head);
        ListNode curr = sentinel;
        for (int i = 0; i < l - n; i++) {
            curr = curr.next;
        }
        // 找到第l-n个节点

        // 跳过第l-n+1个节点
        curr.next = curr.next.next;

        return sentinel.next;

    }


    public static int getLength(ListNode head) {
        int length = 0;
        while (head != null) {
            length++;
            head = head.next;
        }
        return length;
    }

    public static void main(String[] args) {
        ListNode listNode1 = new ListNode(1);
        ListNode listNode2 = new ListNode(2);
        ListNode listNode3 = new ListNode(3);
        ListNode listNode4 = new ListNode(4);
        ListNode listNode5 = new ListNode(5);

        listNode1.next = listNode2;
        listNode2.next = listNode3;
        listNode3.next = listNode4;
        listNode4.next = listNode5;
        listNode5.next = null;

        TestLinkedList.printList(listNode1);
        RemoveNthNodeFromEnd removeNthNodeFromEnd = new RemoveNthNodeFromEnd();
        TestLinkedList.printList(removeNthNodeFromEnd.removeNthFromEnd(listNode1, 2));
    }
}
