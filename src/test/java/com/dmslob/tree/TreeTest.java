package com.dmslob.tree;

import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class TreeTest {

    /*
    *                   1
    *                /    \
    *              4        7
    *            /  \     /  \
    *          2     3   5    4
    *              /
    *             2
     */
    @Test
    public void should_find_max_path_sum() {
        // given
        var expectedMaxPathSum = 13;
        // left branch
        var leftTwo = new TreeNode(2, null, null);
        var leftTwoForThree = new TreeNode(2, null, null);
        var leftThree = new TreeNode(3, leftTwoForThree, null);
        var leftFour = new TreeNode(4, leftTwo, leftThree);
        // right branch
        var rightFour = new TreeNode(4, null, null);
        var rightFive = new TreeNode(5, null, null);
        var rightSeven = new TreeNode(7, rightFive, rightFour);
        var root = new TreeNode(1, leftFour, rightSeven);
        // when
        var maxPathSum = maxPathSum(root);
        // then
        assertThat(maxPathSum).isEqualTo(expectedMaxPathSum);
    }

    /*
     *                   6
     *                /     \
     *             -13       14
     *                \     /   \
     *                -8   13     15
     *                   /
     *                 7
     *
     */
    @Test
    public void should_find_max_path_sum_with_negative() {
        // given
        var expectedMaxPathSum = 49;
        // left branch
        var left8 = new TreeNode(-8, null, null);
        var left13 = new TreeNode(-13, null, left8);
        // right branch
        var right7 = new TreeNode(7, null, null);
        var right15 = new TreeNode(15, null, null);
        var right13 = new TreeNode(13, right7, null);
        var right14 = new TreeNode(14, right13, right15);
        var root = new TreeNode(6, left13, right14);

        // when
        var maxPathSum = new Solution().maxPathSum(root);
        // then
        assertThat(maxPathSum).isEqualTo(expectedMaxPathSum);
    }

    // O(n)
    private int maxPathSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int maxLeftPath = maxPathSum(root.left());
        int maxRightPath = maxPathSum(root.right());
        return Math.max(maxLeftPath, maxRightPath) + root.value();
    }

    private record TreeNode(int value, TreeNode left, TreeNode right) {
    }

    private static class Solution {
        private int answer;

        int maxPathSum(TreeNode root) {
            helper(root);
            return answer;
        }

        int helper(TreeNode node) {
            if (node == null) {
                return 0;
            }
            int maxLeftPath = Math.max(helper(node.left()), 0);
            int maxRightPath = Math.max(helper(node.right()), 0);
            answer = Math.max(answer, maxLeftPath + maxRightPath + node.value());
            return Math.max(maxLeftPath, maxRightPath) + node.value();
        }
    }
}
