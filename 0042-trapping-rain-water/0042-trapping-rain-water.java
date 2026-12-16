class Solution {
    public int trap(int[] height) {
        int[] leftMax=new int[height.length];
        int[] rightMax=new int[height.length];
        int lmax=height[0];
        for(int i=0;i<height.length;i++){
            lmax=Math.max(lmax,height[i]);
            leftMax[i]=lmax;
        }
        int rmax=height[height.length-1];
        for(int i=height.length-1;i>=0;i--){
            rmax=Math.max(rmax,height[i]);
            rightMax[i]=rmax;
        }
        int rain=0;
        for(int i=0;i<height.length;i++){
            rain+=Math.min(leftMax[i],rightMax[i])-height[i];
        }
        return rain;
    }
}