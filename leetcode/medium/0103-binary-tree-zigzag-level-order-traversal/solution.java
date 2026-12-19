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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
       List<List<Integer>> out=new ArrayList<>();
       if(root==null)return out;

       Deque<TreeNode> q=new ArrayDeque<>();
       q.offerFirst(root);
       int level=1;

       while(!q.isEmpty()){
          int n=q.size();
          List<Integer> ss=new ArrayList<>();
         
          for(int i=1;i<=n;i++){
            if(level%2!=0){
                TreeNode curr=q.pollFirst();
                ss.add(curr.val);

                if(curr.left!=null)q.offerLast(curr.left);
                if(curr.right!=null)q.offerLast(curr.right);
            }

            else{
                 TreeNode curr=q.pollLast();
                ss.add(curr.val);

                if(curr.right!=null)q.offerFirst(curr.right);
                if(curr.left!=null)q.offerFirst(curr.left);
            }
          }
              out.add(ss);
              level++;
       }
       return out;
    }
}