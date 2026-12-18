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
    public List<String> binaryTreePaths(TreeNode root) {
        
        List<String> result = new ArrayList<>();

        findPaths(result,root,"");

        return result;
    }

    public void findPaths(List<String> result,TreeNode root,String path){
        if(root==null){
            //result.add(path);
            return;
        }

        if(path.equals(""))
            path+=String.valueOf(root.val);
        else
            path=path+"->"+String.valueOf(root.val);

        if(root.left==null && root.right==null)
            result.add(path);

        findPaths(result,root.left,path);
        findPaths(result,root.right,path);
    }
}