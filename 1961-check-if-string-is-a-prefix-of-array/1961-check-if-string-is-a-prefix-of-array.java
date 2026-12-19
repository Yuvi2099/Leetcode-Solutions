class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int l=words[0].length();
        if(l>s.length()) return false;
        String x=s.substring(0,l);
        if(!x.equals(words[0])) return false;
        StringBuilder sb=new StringBuilder();
        for(String t:words){
            sb.append(t);
            if(s.equals(sb.toString())) return true;
        }
        return s.equals(sb.toString());
    }
}