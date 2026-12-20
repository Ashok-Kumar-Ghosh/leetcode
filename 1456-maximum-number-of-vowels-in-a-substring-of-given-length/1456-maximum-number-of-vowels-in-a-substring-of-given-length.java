class Solution {
    public int maxVowels(String s, int k) {
        int[] a=new int[s.length()];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='a' || c=='e'||c=='i'||c=='o' || c=='u'){
                a[i]=1;
            }
        }
        for(int i=1;i<a.length;i++){
            a[i]+=a[i-1];
        }
        int l=0;
        int r=k-1;
        int max=0;
        while(r<a.length){
            if(l==0){
                max=Math.max(max,a[r]);
            }else{
                max=Math.max(max,(a[r]-a[l-1]));
            }
            l++;
            r++;
        }
        return max;
    }
}