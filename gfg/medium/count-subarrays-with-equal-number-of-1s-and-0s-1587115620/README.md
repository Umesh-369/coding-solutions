# Subarrays With Equal 1s And 0s

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array  **arr[]**  containing 0s and 1s. Count the number of subarrays having equal number of 0s and 1s.

 **Examples:** 

```
Input: arr[] = [1, 0, 0, 1, 0, 1, 1]
Output: 8
Explanation: The index range for the 8 sub-arrays are: (0, 1), (2, 3), (0, 3), (3, 4), (4, 5),(2, 5), (0, 5), (1, 6)
```

```
Input: arr[] = [1, 1, 1, 1, 0]
Output: 1
Explanation: The index range for the subarray is (3,4).
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T14:07:28.833Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-subarrays-with-equal-number-of-1s-and-0s-1587115620/1)