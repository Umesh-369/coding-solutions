# Delete in a Doubly Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the  **head** of a doubly linked list and an integer  **k**, delete the node at the kth position (1-based indexing) and return the head of the modified list.

 **Examples:** 

```
Input: k = 3,

Output: 1 <-> 3
Explanation: After deleting the node at position 3 (position starts from 1), the updated linked list is 1 <-> 3.

```

```
Input: k = 1,

Output: 5 <-> 2 <-> 9
Explanation: After deleting the node at position 1, the updated linked list is 5 <-> 2 <-> 9.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T10:34:02.273Z  

```java
/* Structure of a Doubly Linked List Node
class Node {
    int data;
    Node next;
    Node prev;

    Node(int val) {
        data = val;
        next = prev = null;
    }
}*/

class Solution {
    public Node delPos(Node head, int k) {
        // code here
        if(head==null)return null;
        if(k==1){
        head=head.next;
        if(head!=null){
        head.prev=null;
        }
         return head;
        }
    
    Node temp=head;
    for(int i=1;i<k && temp!=null;i++){
        temp=temp.next;
    }
    
    if(temp==null)return head;
    
    if(temp.next!=null)temp.next.prev=temp.prev;
    
    if(temp.prev!=null){
        
     temp.prev.next=temp.next;
    }
    return head;
 }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/delete-node-in-doubly-linked-list/1)