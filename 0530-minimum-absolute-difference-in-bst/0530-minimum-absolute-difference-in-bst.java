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
    public int getMinimumDifference(TreeNode root) {
        Queue<TreeNode>queue=new LinkedList<>();
        queue.add(root);
        ArrayList<Integer>list=new ArrayList<>();
        if(root==null){
            return 0;
        }
        while(!queue.isEmpty()){
            int ls=queue.size();
            for(int i=0;i<ls;i++){
               TreeNode curr=queue.poll();
               list.add(curr.val);
               if(curr.left!=null){
                queue.add(curr.left);
               }
               if(curr.right!=null){
                queue.add(curr.right);
               }
            }
        }
        Collections.sort(list);
        int min=Integer.MAX_VALUE;
        for(int i=1;i<list.size();i++){
            min=Math.min(min,list.get(i)-list.get(i-1));
        }
        return min;
    }
}