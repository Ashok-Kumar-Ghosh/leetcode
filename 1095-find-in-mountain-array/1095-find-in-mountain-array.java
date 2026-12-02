/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int s=0;
        int e=mountainArr.length()-1;
        while(s<e){
            int m=s+(e-s)/2;
            if(mountainArr.get(m)>mountainArr.get(m+1)){
                e=m;
            }else {
                s=m+1;
            }
        }
        int l=0;
        int r=e;
        while(l<=r){
            int m=l+(r-l)/2;
            if(mountainArr.get(m)>target){
                r=m-1;
            }else if(mountainArr.get(m)<target){
                l=m+1;
            }else {
                return m;
            }
        }
        int m=s+1;
        int n=mountainArr.length()-1;
        while(m<=n){
            int k=m+(n-m)/2;
            if(mountainArr.get(k)>target){
                m=k+1;
            }else if(mountainArr.get(k)<target){
                n=k-1;
            }else{
                return k;
            }
        }
        return -1;
    }
}