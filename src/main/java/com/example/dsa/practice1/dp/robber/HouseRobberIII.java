package com.example.dsa.practice1.dp.robber;

import com.example.dsa.practice1.common.BinaryTreeUtil;
import com.example.dsa.practice1.common.TreeNode;

/**
 * The thief has found himself a new place for his thievery again. There is only one entrance to this area, called root.
 * Besides the root, each house has one and only one parent house. After a tour, the smart thief realized that all houses
 * in this place form a binary tree. It will automatically contact the police if two directly-linked houses were broken
 * into on the same night.
 * <p>
 * Given the root of the binary tree, return the maximum amount of money the thief can rob without alerting the police.
 * <p>
 * Input: root = [3,2,3,null,3,null,1]
 * Output: 7
 * Explanation: Maximum amount of money the thief can rob = 3 + 3 + 1 = 7.
 */
public class HouseRobberIII {

    static void main(String[] args) {
        TreeNode root = BinaryTreeUtil.createBinaryTree(new Integer[]{3, 2, 3, null, 3, null, 1}, 0);
        int result = rob(root);
        System.out.println(result + " " + (result == 7));
        root = BinaryTreeUtil.createBinaryTree(new Integer[]{3, 4, 5, 1, 3, null, 1}, 0);
        result = rob(root);
        System.out.println(result + " " + (result == 9));
    }

    static class Tuple{
        int robbed, skipped;
        Tuple(int robbed, int skipped){
            this.robbed = robbed;
            this.skipped = skipped;
        }
    }

    private static Tuple dfs(TreeNode node){
        if (node == null){
            return new Tuple(0, 0);
        }
        Tuple left = dfs(node.left);
        Tuple right = dfs(node.right);
        Tuple res = new Tuple(0, 0);
        res.robbed = node.value + left.skipped + right.skipped;
        res.skipped = Math.max(left.robbed, left.skipped) + Math.max(right.robbed, right.skipped);
        return res;
    }

    private static int rob(TreeNode root){
        Tuple result = dfs(root);
        return Math.max(result.robbed, result.skipped);
    }
}
