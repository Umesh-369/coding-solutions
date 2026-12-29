/* Structure of a Binary Search Tree node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
}; */

class Solution {
    public Node delNode(Node root, int x) {
        // code here
        if(root==null)return root;
        
        if(root.data<x){
            root.right=delNode(root.right,x);
            return root;
        }
        else if(root.data>x){
            root.left=delNode(root.left,x);
            return root;
        }
        else{
            if(root.left==null)return root.right;
            if(root.right==null)return root.left;
            
            Node curr=root.right;
            
            while(curr.left!=null){
                curr=curr.left;
            }
            
            root.data=curr.data;
            root.right=delNode(root.right,curr.data);
            
        }
        return root;
    }
}