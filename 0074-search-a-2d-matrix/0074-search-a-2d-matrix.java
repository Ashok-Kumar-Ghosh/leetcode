class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int s=0;
        int e=matrix.length-1;
        int index=Integer.MIN_VALUE;
        if(target<matrix[0][0] || target>matrix[matrix.length-1][matrix[0].length-1]){
            return false;
        }
        while(s<=e){
            int m=s-(s-e)/2;
            if(target>matrix[m][0]){
                s=m+1;
            }else if(target<matrix[m][0]){
                e=m-1;
            }else{
                index=m;
                break;
            }
        }
        if(index==Integer.MIN_VALUE){
            index=e;
        }
        int l=0;
        int r=matrix[0].length-1;
        while(l<=r){
            int m=l-(l-r)/2;
            if(target>matrix[index][m]){
                l=m+1;
            }else if(target<matrix[index][m]){
                r=m-1;
            }else{
                return true;
            }
        }
        return false;  
    }
}