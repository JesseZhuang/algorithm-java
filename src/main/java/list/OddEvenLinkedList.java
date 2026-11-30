package list;

import struct.ListNode;

/**
 * LeetCode 328, medium, tags: linked list, two pointers.
 * Groups nodes at odd positions before nodes at even positions, preserving the order within each group.
 */
public final class OddEvenLinkedList {

    private OddEvenLinkedList() {
    }

    // O(n) time, O(1) extra space.
    public static ListNode oddEvenList(ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode odd = head;
        ListNode evenHead = head.next;
        ListNode even = evenHead;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }

        odd.next = evenHead;
        return head;
    }
}
