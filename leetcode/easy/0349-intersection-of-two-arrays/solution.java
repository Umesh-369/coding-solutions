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