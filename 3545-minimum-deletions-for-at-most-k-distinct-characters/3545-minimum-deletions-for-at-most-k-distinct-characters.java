class Solution {
    public int minDeletion(String s, int k) {
        int[]arr=new int[26];
        for(char ch:s.toCharArray()){
            arr[ch-'a']++;
        }
        int count=0;
        for(int i:arr){
            if(i!=0) count++;
        }
        if(count<=k) return 0;
        int d=count-k;
        int ans=0,idx=0;
        Arrays.sort(arr);
        while(idx<arr.length && d>0){
            if(arr[idx]!=0){
                ans+=arr[idx];
                d--;
            }
            idx++;
        }
        return ans;
    }
}