/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int maxPathSum(TreeNode root) {
        maxPathSum1(root);
        return result;
    }
    int result = Integer.MIN_VALUE;
    public int maxPathSum1(TreeNode root) {
        if(root == null)
            return 0;
        int leftNode = maxPathSum1(root.left);
        int rightNode = maxPathSum1(root.right);
        int nodeValue = root.val;
        int allValue = root.val + leftNode + rightNode;
        int leftValue = root.val +leftNode;
        int rightValue = root.val + rightNode;
        int max = Math.max(
                Math.max(nodeValue, allValue),
                Math.max(leftValue, rightValue)
        );
        result = Math.max(result,max);

        return Math.max(Math.max(leftValue,rightValue),nodeValue);
    }
}
