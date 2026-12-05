class Solution {
    public boolean isPowerOfThree(int n) {
         if (n <= 0) return false;
        double num = Math.log(n) / Math.log(3);
        double nearest = Math.round(num);
        return Math.abs(num - nearest) < 1e-10;
    }
}