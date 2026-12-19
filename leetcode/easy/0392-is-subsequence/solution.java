class Solution {
    public boolean isSubsequence(String s, String t) {
        int m=s.length();
        int n=t.length();
        if(m==0)return true;
        int i=0;
        for(int j=0;j<n;j++){
            if(t.charAt(j)==s.charAt(i)){
                i++;
                if(i==m)return true;
            }
        }
        if(i==m)return true;
        return false;
    }
}