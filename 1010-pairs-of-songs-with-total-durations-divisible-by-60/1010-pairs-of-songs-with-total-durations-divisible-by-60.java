class Solution {
    public int numPairsDivisibleBy60(int[] time) {
        int[] a=new int[60];
        int pair=0;
        for(int i=0;i<time.length;i++){
            time[i] = time[i] % 60;
            if (time[i] == 0) {
                pair+= a[0];
            } else {
                int m = 60 - time[i];
                pair += a[m] ;
            }
            a[time[i]] += 1;
        }
        return pair;
    }
}