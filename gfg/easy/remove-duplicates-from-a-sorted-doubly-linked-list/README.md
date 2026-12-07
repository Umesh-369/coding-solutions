# Remove duplicates from a sorted DLL

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a doubly linked list of  **n** nodes sorted by values, remove duplicate nodes present in the linked list.

 **Examples:** 

```
Input: head: 1<->1<->1<->2<->3<->4
Output: 1<->2<->3<->4
Explanation: Only the first occurance of node with value 1 is retained along with other distinct values. 
```

```
Input: head: 1<->2<->2<->3<->3<->4<->4
Output: 1<->2<->3<->4
Explanation:
Only the first occurance of nodes with values 2, 3 and 4 are retained, rest repeating nodes are deleted.
```

 **Constraint:** 
1 ≤ n ≤ 105

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T08:25:33.813Z  

```java
/* Structure of a link list node
class Node {
    int data;  // value stored in node
    Node next;
    Node prev;

    Node(int value) {
        data = value;
        next = null;
        prev = null;
    }
}
*/
class Solution {
    Node removeDuplicates(Node head) {
        // code here
       if(head==null)return head;
       
       Node curr=head;
       while(curr.next!=null){
           
            if(curr.data==curr.next.data){
                curr.next=curr.next.next;
              if(curr.next!=null)curr.next.prev=curr;
            }
           else{
           curr=curr.next;
           }
       }
       return head;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/remove-duplicates-from-a-sorted-doubly-linked-list/1)