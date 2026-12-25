class Solution {
    public int minTimeToType(String word) {
        int time=word.length();
        char dh='a';
        for(char ch:word.toCharArray()){
            int d=Math.abs(ch-dh);
            time+=Math.min(d,26-d);
            dh=ch;
        }
        return time;
    }
}