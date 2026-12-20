class Solution {
    public int numberOfRounds(String loginTime, String logoutTime) {
        Integer s1=Integer.parseInt(loginTime.substring(0,2));
        Integer s2=Integer.parseInt(loginTime.substring(3));
        Integer f1=Integer.parseInt(logoutTime.substring(0,2));
        Integer f2=Integer.parseInt(logoutTime.substring(3));
        int s=s1*60+s2;
        int e=f1*60+f2;
        if(s>e) e+=24*60;
        return Math.max(0,(int)Math.floor(e/15.00)-(int)Math.ceil(s/15.00));
    }
}