package com.dmslob.easy;

import org.testng.annotations.Test;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
public class MergeTwoSortedListsTest {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    /**
     * Merges two sorted linked lists, node1 and node2, into one sorted list.
     * The method is iterative and uses a dummy node to simplify list construction.
     *
     * @param node1 The head of the first sorted linked list.
     * @param node2 The head of the second sorted linked list.
     * @return The head of the merged sorted linked list.
     */
    ListNode merge(ListNode node1, ListNode node2) {
        // Create a dummy node to serve as the start of the merged list.
        // This makes handling the insertion of the first node easier.
        ListNode dummyHead = new ListNode(-1);
        // 'current' will track the last node in the merged list.
        ListNode current = dummyHead;
        // Traverse both lists until one of them becomes null
        while (node1 != null && node2 != null) {
            // Compare the values of the current nodes in node1 and node2
            if (node1.val <= node2.val) {
                // If node1's value is smaller or equal, append it to the merged list
                current.next = node1;
                // Move node1's pointer to the next node
                node1 = node1.next;
            } else {
                // If node2's value is smaller, append it to the merged list
                current.next = node2;
                // Move node2's pointer to the next node
                node2 = node2.next;
            }
            // Move the merged list's 'current' pointer forward to the newly added node
            current = current.next;
        }
        // After the loop, one list might still have remaining nodes.
        // Append the rest of the non-null list to the merged list.
        if (node1 != null) {
            current.next = node1;
        } else if (node2 != null) {
            current.next = node2;
        }
        // The merged list starts at dummyHead.next (the actual first node).
        return dummyHead.next;
    }

    @Test
    public void should_merge_sorted_lists() {
        // given
        ListNode node5 = new ListNode(5, null);
        ListNode node3 = new ListNode(3, node5);
        ListNode node1 = new ListNode(1, node3);

        ListNode node6 = new ListNode(6, null);
        ListNode node4 = new ListNode(4, node6);
        ListNode node2 = new ListNode(2, node4);
        // when
        var merged = merge(node1, node2);
        // then
        while(merged != null){
            System.out.println(merged.val);
            merged = merged.next;
        }
    }
}