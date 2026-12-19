# Stack using Queue

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Implement a  **Stack** using Queue data structure, this stack has no fixed capacity and can grow dynamically until memory is available. The Stack must support the following operations:

 **(i)** **push(x):**  Insert an element x at the top of the stack. **(ii)**   **pop():** Remove the element from the top of the stack, if stack is empty do nothing. **(iii)**   **top():** Return top element if not empty, else -1. **(iv)**   **size()** **:**  Return the number of elements currently in the stack.

There will be a sequence of queries  **queries[][]**. The queries are represented in numeric form:

- 1 x: Call push(x)
- 2: Call pop()
- 3: Call top()
- 4: Call size()

You just have to implement the functions push, pop, top and size. The driver code will handle the input and output.

 **Examples:** 

```
Input: queries[][] = [[1, 5], [1, 3], [1, 4], [3], [2], [4]]
Output: [4, 2]
Explanation: Queries on queue are as follows:
push(5): Insert 5 at the top of the stack.
push(3): Insert 3 at the top of the stack.
push(4): Insert 4 at the top of the stack.
top(): Return the top element i.e 4.
pop(): Remove the top element 4 from the stack.
size(): Stack contains 2 elements return 2.
``` ```
Input: queries[][] = [[4], [3], [1, 10], [3]]
Output: [0, -1, 10]
Explanation: Queries on queue are as follows:
size(): Stack contains 0 elements return 0.
top(): Stack is empty return -1.
push(10): Insert 10 at the top of the stack.
top(): Return the top element i.e 10.
```

## Solution

**Language:** Java  
**Runtime:** 0.33 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T16:44:00.707Z  

```java
class myStack {
    Queue<Integer> q=new LinkedList<>();
    void push(int x) {
        // Inserts an element x at the top of the stack
        int n=q.size();
        q.offer(x);
        while(n-->0)q.offer(q.poll());
    }

    void pop() {
        // Removes an element from the top of the stack
        if(!q.isEmpty())q.poll();
        
    }

    int top() {
        // Returns the top element of the stack
        // If stack is empty, return -1
        if(q.isEmpty())return -1;
        else{
            return q.peek();
        }
    }

    int size() {
        // Returns the current size of the stack
        return q.size();
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/stack-using-queue/1)