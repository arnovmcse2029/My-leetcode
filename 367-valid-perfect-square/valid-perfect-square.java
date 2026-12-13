class Solution {
    public boolean isPerfectSquare(int num) {
        int l=1,r=num;
        while(l<=r){
            int mid =(l+r)/2;
            long val =1l*mid*mid;
            if(val==num)
            return true;
            else if(val>num)
            r=mid-1;
            else
            l=mid+1;
        }
        return false;
    }
}