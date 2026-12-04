class Solution {
    public int countSubarray(int[] arr) {
        // code here
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]==0)arr[i]=-1;
        }
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int count=0;
        int prefix=0;
        
        for(int i=0;i<n;i++){
            prefix+=arr[i];
            int key=prefix;
            if(map.containsKey(key)){
                count+=map.get(key);
            }
            map.put(prefix,map.getOrDefault(prefix,0)+1);
        }
        
        return count;
    }
}