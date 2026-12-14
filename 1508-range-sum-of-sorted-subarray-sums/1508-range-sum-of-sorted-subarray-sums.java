class Solution {
    public int rangeSum(int[] nums, int n, int left, int right) {
        ArrayList<Long> a=new ArrayList<>();
        for(int i=0;i<n;i++){
            long sum=0;
            for(int j=i;j<n;j++){
                sum+=nums[j];
                a.add(sum);
            }
        }
        Collections.sort(a);
        for(int i=1;i<a.size();i++){
            a.set(i,(a.get(i)+a.get(i-1))%1000000007);
        }
        left=left-1;
        right=right-1;
        if (left == 0) {
            long val = a.get(right) % 1000000007;
            return (int) val;
        } else {
            long diff = (a.get(right) - a.get(left - 1)+1000000007) % 1000000007;
            return (int) diff;
        }
    }
}