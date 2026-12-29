class Solution {
    public int accountBalanceAfterPurchase(int p) {
        int r=p%10;
        int d=10-r;
        if(r>=5) p+=d;
        else p-=r;
        return 100-p;
    }
}