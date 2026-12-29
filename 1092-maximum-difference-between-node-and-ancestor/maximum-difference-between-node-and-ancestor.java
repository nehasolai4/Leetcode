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
    public int maxAncestorDiff(TreeNode root) {
        
        int result = findMaxValue(root,root.val,root.val);
        return result;
    }

    public int findMaxValue(TreeNode root, int max, int min){
        if(root == null){
            return 0;
        }

        max=Math.max(max,root.val);
        min=Math.min(min,root.val);

        int leftDiff=findMaxValue(root.left,max,min);
        int rightDiff=findMaxValue(root.right,max,min);



        return Math.max(leftDiff,Math.max(rightDiff,Math.abs(max-min)));
    }
}