package com.dmslob.tree;

import org.testng.annotations.Test;

import java.util.Objects;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * Binary search tree test
 */
public class BSTTest {

    @Test
    public void should_search_by_value() {
        // given
        var expectedResult = 3;
        var target = 3;
        var n1 = new Node(1, null, null);
        var n3 = new Node(3, null, null);
        var n5 = new Node(5, n3, null);
        var root = new Node(2, n1, n5);
        // when
        var actualResult = binarySearch(root, target);
        // then
        assertThat(actualResult).isNotNull();
        assertThat(actualResult.value)
                .isEqualTo(expectedResult);
    }

    @Test
    public void should_verify_if_BST_is_valid() {
        // given
        var n1 = new Node(1, null, null);
        var n3 = new Node(3, null, null);
        var n5 = new Node(5, n3, null);
        var root = new Node(2, n1, n5);
        // when
        var actualResult = isValidBST(root);
        // then
        assertThat(actualResult).isTrue();
    }

    private Node binarySearch(Node root, Integer target) {
        if (root == null) return null;
        if (Objects.equals(root.value, target)) return root;
        if (target > root.value) {
            return binarySearch(root.right, target);
        } else {
            return binarySearch(root.left, target);
        }
    }

    private boolean isValidBST(Node root) {
        if (root == null) return true;
        return helper(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean helper(Node root, int lowest, int highest) {
        if (root == null) return true;
        if (root.value <= lowest || root.value >= highest) {
            return false;
        }
        return helper(root.left, lowest, root.value)
                && helper(root.right, root.value, highest);
    }

    record Node(Integer value, Node left, Node right) {
    }
}
