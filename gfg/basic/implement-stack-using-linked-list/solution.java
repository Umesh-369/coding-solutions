/* Structure of linked list Node
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}*/

class myStack {
    private Node top;
    int count;
    public myStack() {
        // Initialize your data members
        this.top=null;
        this.count=0;
    }

    public boolean isEmpty() {
        // check if the stack is empty
        return top==null;
    }

    public void push(int x) {
        // Adds an element x at the rear of the stack.
        Node newnode=new Node(x);
        newnode.next=top;  //insert at first
        top=newnode;
        count++;
    }

    public void pop() {
        // Removes the front element of the stack.
        if(top!=null){
            top=top.next; //delete at first
            count--;
        }
    }

    public int peek() {
        // Returns the front element of the stack.
        // If stack is empty, return -1.
        if(top==null)return -1;
        return top.data;
    }

    public int size() {
        // Returns the current size of the stack.
          return count;
       }
       
    
}
