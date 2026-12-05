# Remove Every k'th in Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a singly linked list  **head**,  your task is to remove every  **kth**  node from the linked list.

 **Note:** If head is equal to null the driver code will print -1.

 **Examples:** 

```
Input: k = 2

Output: 

Explanation: After removing every 2nd node of the linked list, the resultant linked list will be: 1 -> 3 -> 5.
```

```
Input: k = 3

Output: 

Explanation: After removing every 3rd node of the linked list, the resultant linked list will be: 1 -> 2 -> 4 -> 5 -> 7 -> 8 -> 10.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T06:44:01.449Z  

```java
/* structure for link list node
class Node {
    Node next;
    int data;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/
class Solution {
    Node deleteK(Node head, int k) {
        // Your code here
        if(head==null || k<=1)return null;
    
        int count=0;
        Node prev=null;
        Node temp=head;
        while(temp!=null){
            count++;
            if(count%k==0){
              prev.next=temp.next;
            }
            else{
                prev=temp;
            }
            temp=temp.next;
             
        }
        return head;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/remove-every-kth-node/1)