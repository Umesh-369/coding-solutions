class Solution {
    public ArrayList<Integer> subsetSums(int[] arr) {
        // code here
        int n=arr.length;
        ArrayList<Integer> li=new ArrayList<>();
        solve(0,arr,0,li);
        return li;
    }
    
    
    
public void solve(int i,int[] arr,int sum,ArrayList<Integer> li){
      
      if(i==arr.length){
          li.add(sum);
          return ;
      }   
      
   
      solve(i+1,arr,sum+arr[i],li);

      solve(i+1,arr,sum,li);
      
    }
}