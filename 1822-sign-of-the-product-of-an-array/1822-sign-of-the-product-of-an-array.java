class Solution {
    public int arraySign(int[] nums) {
        int neg=0;
        int z=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                neg++;
            }
            if(nums[i]==0){
                z++;
            }
        }
        if(neg%2==0 && z==0){
            return signFunc(1);
        }else if((neg%2)!=0 && z==0){
            return signFunc(-1);
        }else{
            return signFunc(0);
        }
    }
    public int signFunc(long x){
        if(x<0){
            return -1;
        }else if(x>0){
            return 1;
        }else{
            return 0;
        }
    }
}