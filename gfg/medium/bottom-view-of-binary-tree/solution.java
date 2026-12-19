/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;

    }
}
*/

class Solution {
    public ArrayList<Integer> bottomView(Node root) {
        // code here
        Queue<pair> q=new LinkedList<>();
        ArrayList<Integer> li=new ArrayList<>();
        if(root==null)return li;
       
        q.offer(new pair(root,0));
        TreeMap<Integer,Integer> map=new TreeMap<>();
        
        while(!q.isEmpty()){
            pair curr=q.poll();
            Node node=curr.node;
            int line=curr.line;
            
            map.put(line,node.data);
            
            if(node.left!=null)q.offer(new pair(node.left,line-1));
            if(node.right!=null)q.offer(new pair(node.right,line+1));
            
        }
        
        for(int value:map.values()){
            li.add(value);
        }
        return li;
    }
    
    class pair{
        Node node;
        int line;
        pair(Node node,int line){
            this.node=node;
            this.line=line;
        }
    }
}