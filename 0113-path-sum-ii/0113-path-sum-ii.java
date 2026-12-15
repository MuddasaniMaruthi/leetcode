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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>list=new ArrayList<>();
        find(root,targetSum,ans,list);
        return ans;
    }
    static void find(TreeNode root,int targetSum, List<List<Integer>>ans, List<Integer>list){
        if(root==null){
            return ;
        }
        list.add(root.val);
        if(root.left==null&&root.right==null){
            if(targetSum==root.val){
                ans.add(new ArrayList<>(list));
            }
        }
        find(root.left,targetSum-root.val,ans,list);
        list.remove(list.size()-1);
        list.add(root.val);
        find(root.right,targetSum-root.val,ans,list);
        list.remove(list.size()-1);
    }
}