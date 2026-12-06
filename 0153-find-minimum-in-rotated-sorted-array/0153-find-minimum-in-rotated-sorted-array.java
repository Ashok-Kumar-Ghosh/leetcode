class Solution {
    public int findMin(int[] nums) {
        int a=pivot(nums);
        if(a<nums.length-1 && a>=0){
            return nums[a+1];
        }else{
            return nums[0];
        }
    }
    public int pivot(int[] nums){
        int s=0;
        int e=nums.length-1;
        while(s<=e){
            int m=s+(e-s)/2;
            if(m>s && nums[m]<nums[m-1]){
                return m-1;
            }
            if(m<e && nums[m]>nums[m+1]){
                return m;
            }
            if(nums[m]>=nums[s]){
                s=m+1;
            }else{
                e=m-1;
            }
        }
        return -1;
    }
}