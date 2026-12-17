class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer>list=new ArrayList<>();
        int n=s.length();
        int l=p.length();
        if(l>n) return list;
        int[]a=new int[26];
        int[]b=new int[26];
        for(int i=0;i<l;i++){
            a[p.charAt(i)-'a']++;
            b[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(a,b)) list.add(0);
        for(int i=l;i<n;i++){
            b[s.charAt(i)-'a']++;
            b[s.charAt(i-l)-'a']--;
            if(Arrays.equals(a,b)) list.add(i-l+1);
        }
        return list;
    }
}