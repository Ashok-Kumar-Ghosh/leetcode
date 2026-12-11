class Solution {
    public int maxSubArray(int[] nums) {
       int sum=nums[0];
       int maxSum=nums[0];
       for(int r=1;r<nums.length;r++){
        sum=Math.max(nums[r],sum+nums[r]);
        maxSum=Math.max(maxSum,sum);
       }
       return maxSum;
    }
}   