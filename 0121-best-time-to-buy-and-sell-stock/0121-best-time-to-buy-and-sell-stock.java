class Solution {
    public int maxProfit(int[] prices) {
       int maxprofit=0;
       int min=Integer.MAX_VALUE;
       for(int i:prices){
        if(i<min){
            min=i;
        }else if(i-min>maxprofit){
            maxprofit=i-min;
        }
       }
       return maxprofit;
        
    }
}