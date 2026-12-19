# Intersection of Two Arrays

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integer arrays `nums1` and `nums2`, return *an array of their intersection*. Each element in the result must be **unique** and you may return the result in **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2]

```

 **Example 2:** 

```
Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [9,4]
Explanation: [4,9] is also accepted.

```

 

 **Constraints:** 

- `1 <= nums1.length, nums2.length <= 1000`
- `0 <= nums1[i], nums2[i] <= 1000`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 66.15%)  
**Memory:** 44.4 MB (beats 54.45%)  
**Submitted:** 2026-12-17T17:29:13.578Z  

```java
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        List<Integer> li=new ArrayList<>();
        HashSet<Integer> set1=new HashSet<>();
        HashSet<Integer> set2=new HashSet<>();
        for(int i=0;i<nums1.length;i++)set1.add(nums1[i]);

        for(int i=0;i<nums2.length;i++){set2.add(nums2[i]);}

        for(Integer ele:set2){
            if(set1.contains(ele))li.add(ele);
        }

        int[] arr=new int[li.size()];
        for(int i=0;i<arr.length;i++)arr[i]=li.get(i);
        return arr;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/intersection-of-two-arrays/)