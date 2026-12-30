class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        int first=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(count==0 && nums[i]==1){
                first=i;
                count++;
            }else if(count>0 && nums[i]==1){
                int distance =i-first-1;
                if(distance>=k){
                    first=i;
                    continue;
                }else{
                    return false;
                }
            }
        }
        return true;
    }
}