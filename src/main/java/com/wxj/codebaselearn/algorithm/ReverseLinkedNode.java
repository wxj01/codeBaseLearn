package com.wxj.codebaselearn.algorithm;

public class ReverseLinkedNode {

    class LinkedNode{
        LinkedNode next;
    }

    public LinkedNode reserve(LinkedNode head) {
        LinkedNode pre = null;
        LinkedNode cur = head;

//        1->2->3->null
        while (cur != null) {
            LinkedNode nxt = cur.next;
            cur.next = pre;
            pre = cur;
            cur = nxt;
        }
        return pre;
    }
}
