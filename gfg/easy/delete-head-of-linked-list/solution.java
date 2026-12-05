/* Structure of Linked List Node
class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = next;
    }
} */

class Solution {
    public Node deleteHead(Node head) {
        // code here
        if(head==null)return head;
        
        if(head.next==null){
            head=null ; 
            return head;
            
        }
        
        head=head.next;
        return head;
    }
}