class Solution {
    public boolean squareIsWhite(String c) {
        int a=(int)(c.charAt(0)-'a');
        int b=(int)(c.charAt(1)-'0');
        return (a+b)%2==0;
    }
}