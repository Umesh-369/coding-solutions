/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
} */

class Solution {
    public ArrayList<Integer> topView(Node root) {
        // code here
        ArrayList<Integer> li=new ArrayList<>();
        if(root==null)return li;
        Queue<pair> q=new LinkedList<>();
        TreeMap<Integer,Integer> map=new TreeMap<>();
        
        q.offer(new pair(root,0));
        while(!q.isEmpty()){
            pair curr=q.poll();
            Node node=curr.node;
            int line=curr.line;
            
            if(!map.containsKey(line))map.put(line,node.data);
            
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
        int line; //Horizontal Distance
        
        pair(Node node,int line){
            this.node=node;
            this.line=line;
        }
    }
}