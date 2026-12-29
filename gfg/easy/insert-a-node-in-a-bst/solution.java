/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public Node insert(Node root, int val) {
        // code here
        if(root==null){
            root=new Node(val);
        }
        
        if(val<root.data){
           root.left=insert(root.left,val);
        }
        if(val>root.data){
            root.right=insert(root.right,val);
        }
        return root;
    }
}
