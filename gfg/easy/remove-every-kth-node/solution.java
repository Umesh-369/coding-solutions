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