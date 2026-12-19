# Binary Tree Zigzag Level Order Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `root` of a binary tree, return *the zigzag level order traversal of its nodes' values*. (i.e., from left to right, then right to left for the next level and alternate between).

 

 **Example 1:** 

```
Input: root = [3,9,20,null,null,15,7]
Output: [[3],[20,9],[15,7]]

```

 **Example 2:** 

```
Input: root = [1]
Output: [[1]]

```

 **Example 3:** 

```
Input: root = []
Output: []

```

 

 **Constraints:** 

- The number of nodes in the tree is in the range `[0, 2000]`.
- `-100 <= Node.val <= 100`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 90.15%)  
**Memory:** 43.4 MB (beats 22.66%)  
**Submitted:** 2026-12-16T09:37:34.851Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/)