# Pair Sum in Sorted Doubly Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a sorted doubly linked list containing distinct positive integers and an integer target, find all pairs of nodes whose values add up to target.

 **Examples :** 

```
Input:

target = 7
Output: [[1, 6], [2, 5]]
Explanation: There are two pairs (1, 6) and (2,5) with sum 7.
```

```
Input: 

target = 6
Output: [[1, 5]]
Explanation: There is one pairs  (1, 5) with sum 6.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T10:50:54.356Z  

```java
/* Structure of Doubly Linked List Node
class Node {
    public int data;
    public Node next;
    public Node prev;

    public Node(int val) {
        data = val;
        next = null;
        prev = null;
    }
}; */

class Solution {
    public ArrayList<ArrayList<Integer>> givenSumPairs(Node head, int target) {
        // code here
        HashSet<Integer> hs=new HashSet<>();
        ArrayList<ArrayList<Integer>> li=new ArrayList<>();
        
        Node temp=head;
        while(temp!=null){
            hs.add(temp.data);
            temp=temp.next;
        }
        
        temp=head;
        while(temp!=null){
            int s=temp.data;
            if(hs.contains(target-s)){
                ArrayList<Integer> arr=new ArrayList<>();
                if(s<target-s){
                arr.add(s);
                arr.add(target-s);
                li.add(arr);
                }
            }
            temp=temp.next;
        }
        
        return li;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-pairs-with-given-sum-in-doubly-linked-list/1)