class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        ArrayList<Integer> li=new ArrayList<>();
        int n=arr.length;
        int[] res=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            
            while(!st.isEmpty() && st.peek()<=arr[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                res[i]=st.peek();
            }
            else{
                res[i]=-1;
            }
            st.push(arr[i]);
        }
        
        for(int i=0;i<n;i++){li.add(res[i]);}
        return li;
    }
}