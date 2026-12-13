class Solution {
    public String replaceDigits(String s) {
        String result="";
        for(int i=0;i<s.length();i++){
            if((i%2)!=0){
                int c=(int)s.charAt(i-1);
                result+=(char)(c+(int)(s.charAt(i)-'0'));
            }else{
                result+=s.charAt(i);
            }
        }
        return result;
    }
}