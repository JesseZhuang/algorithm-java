package list;

import org.junit.jupiter.api.Test;
import struct.ListNode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OddEvenLinkedListTest {

    @Test
    void testFirstExample() {
        verify(new int[]{1, 2, 3, 4, 5}, 1, 3, 5, 2, 4);
    }

    @Test
    void testSecondExample() {
        verify(new int[]{2, 1, 3, 5, 6, 4, 7}, 2, 3, 6, 7, 1, 5, 4);
    }

    @Test
    void testEmptyList() {
        verify(new int[]{});
    }

    @Test
    void testSingleNode() {
        verify(new int[]{-1}, -1);
    }

    @Test
    void testTwoNodes() {
        verify(new int[]{2, 1}, 2, 1);
    }

    @Test
    void testEvenLengthRelinksOriginalNodes() {
        ListNode head = ListNode.createFromArray(new int[]{-3, 2, -3, -5, 2, -5});
        ListNode second = head.next;
        ListNode third = second.next;
        ListNode fourth = third.next;
        ListNode fifth = fourth.next;
        ListNode sixth = fifth.next;

        ListNode current = OddEvenLinkedList.oddEvenList(head);
        ListNode[] expectedNodes = {head, third, fifth, second, fourth, sixth};
        int[] expectedValues = {-3, -3, 2, 2, -5, -5};
        for (int i = 0; i < expectedNodes.length; i++) {
            assertTrue(current == expectedNodes[i], "Original node at output index " + i);
            assertEquals(expectedValues[i], current.val);
            current = current.next;
        }
        assertTrue(current == null, "List should end after the expected nodes");
    }

    private void verify(int[] input, int... expected) {
        ListNode current = OddEvenLinkedList.oddEvenList(ListNode.createFromArray(input));
        for (int value : expected) {
            assertNotNull(current);
            assertEquals(value, current.val);
            current = current.next;
        }
        assertTrue(current == null, "List should end after the expected nodes");
    }
}
