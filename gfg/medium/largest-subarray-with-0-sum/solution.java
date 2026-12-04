class Solution {
    int maxLength(int arr[]) {
        // code here
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        int maxlen=0;
        int prefix=0;
        for(int i=0;i<n;i++){
          prefix+=arr[i];
          
          int key=prefix;
          if(map.containsKey(key)){
              maxlen=Math.max(maxlen,i-map.get(key));
          }
          else{
             map.put(prefix,i);
          }
          
        }
        return maxlen;
    }
}