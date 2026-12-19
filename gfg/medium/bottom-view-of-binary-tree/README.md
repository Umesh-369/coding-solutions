# Bottom View of Binary Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary tree, and your task is to return its bottom view. The bottom view of a binary tree is the set of nodes visible when the tree is viewed from the bottom.

 **Note:** If there are multiple bottom-most nodes for a horizontal distance from the root, then the latter one in the level order traversal is considered.

 **Examples :** 

```
Input: root = [1, 2, 3, 4, 5, N, 6]
    
Output: [4, 2, 5, 3, 6]
Explanation: The Green nodes represent the bottom view of below binary tree.
    

``` ```
Input: root = [20, 8, 22, 5, 3, 4, 25, N, N, 10, 14, N, N, 28, N]
    
Output: [5, 10, 4, 28, 25]
Explanation: The Green nodes represent the bottom view of below binary tree.
    
```

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T16:35:44.992Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/bottom-view-of-binary-tree/1)