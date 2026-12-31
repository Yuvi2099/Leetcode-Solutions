class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int count=0;
        int[]res=new int[2];
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    res[count]=nums[i];
                    count++;
                    break;
                }
            }
        }
        return res;
    }
}