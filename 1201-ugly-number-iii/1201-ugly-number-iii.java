class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab=lcm(a,b);
        long bc=lcm(b,c);
        long ac=lcm(a,c);
        long full=lcm(ab,c);
        long l=1,r=2_000_000_000L;
        while(l<r){
            long mid=l+(r-l)/2;
            long cnt=mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ac + mid/full;
            if(cnt>=n) r=mid;
            else l=mid+1;
        }
        return (int)l;
    }
    private long gcd(long x, long y){
        while(y!=0){
            long temp=x%y;
            x=y;
            y=temp;
        }
        return x;
    }
    private long lcm(long x, long y){
        return x/gcd(x,y)*y;
    }
}