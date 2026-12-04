class Solution {
    public int maxLen(int[] arr) {
        // code here
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<n;i++){
            if(arr[i]==0)arr[i]=-1;
        }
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