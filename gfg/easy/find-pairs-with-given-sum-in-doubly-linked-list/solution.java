/* Structure of Doubly Linked List Node
class Node {
    public int data;
    public Node next;
    public Node prev;

    public Node(int val) {
        data = val;
        next = null;
        prev = null;
    }
}; */

class Solution {
    public ArrayList<ArrayList<Integer>> givenSumPairs(Node head, int target) {
        // code here
        HashSet<Integer> hs=new HashSet<>();
        ArrayList<ArrayList<Integer>> li=new ArrayList<>();
        
        Node temp=head;
        while(temp!=null){
            hs.add(temp.data);
            temp=temp.next;
        }
        
        temp=head;
        while(temp!=null){
            int s=temp.data;
            if(hs.contains(target-s)){
                ArrayList<Integer> arr=new ArrayList<>();
                if(s<target-s){
                arr.add(s);
                arr.add(target-s);
                li.add(arr);
                }
            }
            temp=temp.next;
        }
        
        return li;
    }
}