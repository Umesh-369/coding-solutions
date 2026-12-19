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
