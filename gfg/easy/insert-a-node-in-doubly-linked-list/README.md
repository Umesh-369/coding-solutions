# Insertion in a Doubly Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the  **head**  of a doubly-linked list, a position  **p,**  and an integer  **x.**  Insert a new node with value x at the position just after pth node (0-based indexing) in the doubly linked list and return the head of the modified list.

 **Examples:** 

```
Input: p = 2, x = 6

Output: 2 <-> 4 <-> 5 <-> 6
Explanation: Insert a node of value 6 after the 2nd node.

```

```
Input: p = 0, x = 44 

Output: 1 <-> 44 <-> 2 <-> 3 <-> 4
Explanation: Insert a node of value 44 after the 0th node.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T10:19:07.496Z  

```java
/* Structure of Doubly Linked List Node
class Node
{
    int data;
    Node next;
    Node prev;
    Node(int data)
    {
        this.data = data;
        next = prev = null;
    }
}
*/

class Solution {
    Node insertAtPos(Node head, int p, int x) {
        // code here
        Node newnode=new Node(x);
        if(head==null)return newnode;
        
        Node temp=head;
        for(int i=1;i<=p;i++){
            temp=temp.next;
        }
        newnode.next=temp.next;
        
        if(temp.next!=null){
         temp.next.prev=newnode;    
        }
        
        temp.next=newnode;
        newnode.prev=temp;
        return head;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/insert-a-node-in-doubly-linked-list/1)