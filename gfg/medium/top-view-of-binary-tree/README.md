# Top View of Binary Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary tree, task is to return its top view. The top view of a binary tree is the set of nodes visible when the tree is viewed from the top.

- Return the nodes from the leftmost node to the rightmost node.
- If multiple nodes overlap at the same horizontal position, only the topmost (closest to the root) node is included in the view. 

 **Examples:** 

```
Input: root = [1, 2, 3]
Output: [2, 1, 3]
Explanation: The Green colored nodes represents the top view in the below Binary tree.
 
``` ```
Input: root = [10, 20, 30, 40, 60, 90, 100]
Output: [40, 20, 10, 30, 100]
Explanation: The Green colored nodes represents the top view in the below Binary tree.

```

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T16:05:01.369Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/top-view-of-binary-tree/1)