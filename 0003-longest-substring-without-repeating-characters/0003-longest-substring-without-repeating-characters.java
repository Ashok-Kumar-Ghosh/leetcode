class Solution {
    public int lengthOfLongestSubstring(String s) {
        int longest=0;
        for(int i=0;i<s.length();i++){
            int[] a=new int[128];
            int r=i;
            int l=0;
            while(r<s.length()){
                int c=(int)s.charAt(r);
                if(a[c]==0){
                    l++;
                    a[c]++;
                    r++;
                }else{
                    break;
                }
            }
            longest=Math.max(l,longest);
        }
        return longest;
    }
}