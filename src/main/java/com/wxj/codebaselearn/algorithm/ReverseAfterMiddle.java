package com.wxj.codebaselearn.algorithm;

public class ReverseAfterMiddle {

    public LinkedNode reverseAfterMiddle(LinkedNode head) {

        if(head == null || head.next == null) {
            return head;
        }
        LinkedNode middle = findMiddle(head);
        middle.next = reverseNode(middle.next);
        return head;
    }

    public LinkedNode reverseNode(LinkedNode head) {
        LinkedNode pre = null;
        LinkedNode cur = head;

        while( cur != null) {
            LinkedNode next = cur.next;
            cur.next = pre;
            pre = cur;
            cur = next;
        }
        return pre;
    }

    public LinkedNode findMiddle(LinkedNode head) {
        LinkedNode slow = head;
        LinkedNode fast = head;

        while(fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

}

class LinkedNode{
    int val;
    LinkedNode next;
    LinkedNode(int val){
        this.val = val;
    }
}
