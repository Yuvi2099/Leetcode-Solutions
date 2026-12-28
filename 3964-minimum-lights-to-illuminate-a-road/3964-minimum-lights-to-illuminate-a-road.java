class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[]diff=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int l=Math.max(0,i-lights[i]);
                int r=Math.min(n-1,i+lights[i]);
                diff[l]++;
                if(r+1<n) diff[r+1]--;
            }
        }
        int ans=0,active=0,len=0;
        for(int i=0;i<n;i++){
            active+=diff[i];
            if(active==0) len++;
            else{
                ans+=(len+2)/3;
                len=0;
            }
        }
        ans+=(len+2)/3;
        return ans;
    }
}