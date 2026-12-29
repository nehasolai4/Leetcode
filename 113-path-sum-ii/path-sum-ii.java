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
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
                
        List<Integer> path = new ArrayList<>();


        findPaths(root,targetSum,0,path);

        return result;
    }

    public void findPaths(TreeNode root, int targetSum,int sum,List<Integer> path){
        
        if(root==null)
            return ;
        
        path.add(root.val);

        sum+=root.val;

        if(root.left==null && root.right==null){
            if(sum==targetSum){
                result.add(new ArrayList<>(path));
            }
        }

        findPaths(root.right,targetSum,sum,path);
        findPaths(root.left,targetSum,sum,path);

        path.remove(path.size()-1);

    }
}