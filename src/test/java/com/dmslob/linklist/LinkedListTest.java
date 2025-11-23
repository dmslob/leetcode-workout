package com.dmslob.linklist;

import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class LinkedListTest {

    /**
     * Given the head of a linked list, return the node where the cycle begins.
     * If there is no cycle, return null.
     * <a href="https://leetcode.com/problems/linked-list-cycle-ii/">leetcode task</a>
     */
    private Node detectCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
            if (slow == fast) {
                break;
            }
        }
        if (fast == null || fast.getNext() == null) {
            return null;
        }
        while (head != slow) {
            head = head.getNext();
            slow = slow.getNext();
        }
        return head;
    }

    /**
     * Cycle 1
     * (1)->(4)->(2)->(3)->(5)
     *             \      /
     *                (6)
     */
    @Test
    public void should_return_first_node_of_cycle_c1() {
        // given
        var n6 = new Node(6, null);
        var n5 = new Node(5, n6);
        var n3 = new Node(3, n5);
        var n2 = new Node(2, n3);
        n6.setNext(n2);
        var n4 = new Node(4, n2);
        var n1 = new Node(1, n4);
        // when
        var firstNodeOfCycle = detectCycle(n1);
        // then
        assertThat(firstNodeOfCycle)
                .isNotNull()
                .isEqualTo(n2);
    }

    /**
     * Cycle 2
     * (1)->(3)->(4)
     *   \      /
     *     (2)
     */
    @Test
    public void should_return_first_node_of_cycle_c2() {
        // given
        var n2 = new Node(2, null);
        var n4 = new Node(4, n2);
        var n3 = new Node(3, n4);
        var n1 = new Node(1, n3);
        n2.setNext(n1);
        // when
        var firstNodeOfCycle = detectCycle(n1);
        // then
        assertThat(firstNodeOfCycle)
                .isNotNull()
                .isEqualTo(n1);
    }

    /**
     * No cycle
     * (1)->(3)->(2)
     */
    @Test
    public void should_return_null_when_no_cycle() {
        // given
        var n2 = new Node(2, null);
        var n3 = new Node(3, n2);
        var n1 = new Node(1, n3);
        // when
        var firstNodeOfCycle = detectCycle(n1);
        // then
        assertThat(firstNodeOfCycle)
                .isNull();
    }

    private boolean hasCycle(Node head) {
        if (head == null) return false;
        Node slow = head, fast = head;
        while (fast.getNext() != null && fast.getNext().getNext() != null) {
            fast = fast.getNext().getNext();
            slow = slow.getNext();
            if (fast == slow) return true;
        }
        return false;
    }

    private Node findCycleStart(Node head) {
        if (head == null) return null;
        Node slow = head, fast = head;
        while (fast.getNext() != null && fast.getNext().getNext() != null) {
            fast = fast.getNext().getNext();
            slow = slow.getNext();
            if (fast == slow) {
                return cycleStart(head, slow);
            };
        }
        return null;
    }

    private Node cycleStart(Node head, Node meetingPoint) {
        Node p1 = head;
        Node p2 = meetingPoint;
        while (p1 != p2) {
            p1 = p1.getNext();
            p2 = p2.getNext();
        }
        return p1;
    }

    @Test
    public void should_return_false_when_no_cycle() {
        // given
        var five = new Node(5, null);
        var four = new Node(4, five);
        var three = new Node(3, four);
        var two = new Node(2, three);
        var first = new Node(1, two);
        // when
        var result = hasCycle(first);
        // then
        assertThat(result).isFalse();
    }

    @Test
    public void should_return_true_when_cycle() {
        // given
        var five = new Node(5, null);
        var four = new Node(4, five);
        var three = new Node(3, four);
        var two = new Node(2, three);
        var one = new Node(1, two);
        five.setNext(one);
        // when
        var result = hasCycle(one);
        // then
        assertThat(result).isTrue();
    }

    @Test
    public void should_return_cycle_start_node_when_cycle() {
        // given
        var five = new Node(5, null);
        var four = new Node(4, five);
        var three = new Node(3, four);
        var two = new Node(2, three);
        var one = new Node(1, two);
        five.setNext(two);
        // when
        var result = findCycleStart(one);
        // then
        assertThat(result).isEqualTo(two);
    }

    private Node reverse(Node head) {
        Node prev = null;
        var current = head;
        while (current != null) {
            var next = current.getNext();
            current.setNext(prev);
            prev = current;
            current = next;
        }
        return prev;
    }

    @Test
    public void should_reverse_list() {
        // given
        var five = new Node(5, null);
        var four = new Node(4, five);
        var three = new Node(3, four);
        var two = new Node(2, three);
        var first = new Node(1, two);

        // when
        var result = reverse(first);

        // then
        assertThat(result.data).isEqualTo(5);
        assertThat(result.next.data).isEqualTo(4);

        while (result != null) {
            System.out.println(result.data);
            result = result.next;
        }
    }

    @Test
    public void should_return_true_when_list_is_palindrome() {
        // given
        var four = new Node(1, null);
        var three = new Node(2, four);
        var two = new Node(2, three);
        var first = new Node(1, two);
        // when
        var result = isPalindrome(first);
        // then
        assertThat(result).isTrue();
    }

    public Node findMiddle(Node head) {
        var slowPointer = head;
        var fastPointer = head;

        while (fastPointer.next != null && fastPointer.next.next != null) {
            fastPointer = fastPointer.next.next;
            slowPointer = slowPointer.next;
        }
        return slowPointer;
    }

    private boolean isPalindrome(Node head) {
        if (head == null) {
            return false;
        }
        var middle = findMiddle(head);
        var reversed = reverse(middle);
        while (reversed != null && head != null) {
            if (reversed.getData() != head.getData()) {
                return false;
            }
            reversed = reversed.getNext();
            head = head.getNext();
        }
        return true;
    }

    @Test
    public void should_remove_from_list() {
        // given
        var four = new Node(4, null);
        var three = new Node(3, four);
        var two = new Node(2, three);
        var first = new Node(1, two);
        // when
        var result = remove(first, 3);
        // then
        assertThat(result.getNext().getNext().getData())
                .isEqualTo(4);
    }

    private Node remove(Node head, int data) {
        var result = new Node(0, head);
        var current = result;
        while (current.getNext() != null) {
            if (current.getNext().getData() == data) {
                current.setNext(current.getNext().getNext());
            } else {
                current = current.getNext();
            }
        }
        return result.getNext();
    }

    private Node removeDuplicates(Node head) {
        var current = head;
        while (current != null && current.getNext() != null) {
            if (current.getData() == current.getNext().getData()) {
                current.setNext(current.getNext().getNext());
            } else {
                current = current.getNext();
            }
        }
        return head;
    }

    private static class Node {
        private int data;
        private Node next;

        public Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }

        public int getData() {
            return data;
        }

        public void setData(int data) {
            this.data = data;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }
    }
}
