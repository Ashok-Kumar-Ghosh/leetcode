class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer> ar=new ArrayList<>();
        int[] a=new int[1001];
        for(int i=0;i<nums1.length;i++){
            a[nums1[i]]=1;
        }
        for(int i=0;i<nums2.length;i++){
            if(a[nums2[i]]==1){
                ar.add(nums2[i]);
                a[nums2[i]]+=1;
            }
        }
        int[] arr=new int[ar.size()];
        for(int i=0;i<ar.size();i++){
            arr[i]=ar.get(i);
        }
        return arr;
    }
}