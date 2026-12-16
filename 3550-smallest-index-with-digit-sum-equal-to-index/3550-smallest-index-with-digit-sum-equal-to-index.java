class Solution {
    public int smallestIndex(int[] nums) {
        for(int i=0;i<nums.length;i++){
            int sum=0,d=nums[i];
            while(d!=0){
                sum+=d%10;
                d=d/10;
            }
            if(sum==i) return i;
        }
        return -1;
    }
}