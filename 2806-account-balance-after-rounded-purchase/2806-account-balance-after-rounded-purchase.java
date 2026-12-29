class Solution {
    public int accountBalanceAfterPurchase(int p) {
        int r=p%10;
        if(r>=5) p+=10-r;
        else p-=r;
        return 100-p;
    }
}