/* Structure of a Binary Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public ArrayList<Integer> boundaryTraversal(Node root) {
        // code here
        ArrayList<Integer> out=new ArrayList<>();
       if (root.left != null || root.right != null) {
           out.add(root.data);
       }
                
        addleft(root.left,out);
        inorder(root,out);
        addright(root.right,out);
    
        return out;
    }
    
    
    public void addleft(Node root,ArrayList<Integer> out){
        if(root==null || (root.left==null && root.right==null) )return ;
       
        if (root.left != null || root.right != null) {
           out.add(root.data);
        }
       if (root.left != null) {
           addleft(root.left, out);
       } else {
           addleft(root.right, out);
       }
    }
    
    public void inorder(Node root,ArrayList<Integer> out){
        if(root==null)return ;
        
         inorder(root.left,out);
 
        if(root.left==null && root.right==null)out.add(root.data);
        inorder(root.right,out);
    }
    
    public void addright(Node root,ArrayList<Integer> out){
    if(root==null || (root.left==null && root.right==null) )return ;

        
       if (root.right != null) {
           addright(root.right, out);
       } else {
           addright(root.left, out);
       }
       out.add(root.data);
    }
    
}