/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        this.data = x;
        this.next = null;
    }
} */
class Solution {
    public Node insertPos(Node head, int pos, int val) {
        // code here
        Node newnode=new Node(val);
         
         if(pos==1){
             newnode.next=head;
             head=newnode;
             return head;
         }
         
            Node temp=head;
            
           for(int i=1;i<pos-1 && temp.next!=null;i++){
               temp=temp.next;
           }
            if(temp==null)return head;
            
            newnode.next=temp.next;
            temp.next=newnode;
        
        return head;
    }
}