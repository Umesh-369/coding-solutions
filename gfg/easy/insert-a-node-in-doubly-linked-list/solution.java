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