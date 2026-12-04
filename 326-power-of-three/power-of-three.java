class Solution {
    public boolean isPowerOfThree(int n) {
        int maxpow=(int) Math.pow(3,19);
        return n>0 &&(maxpow % n==0);
    }
}