class Solution {
    public boolean check(int[] nums) {
       return checking(nums,0,0);
    }
    public boolean checking(int[]nums,int i,int count){
        if(count>1){
            return false;
        }
        if(i==nums.length){
            return true;
        }
        if(nums[i]>nums[(i+1)%nums.length]){
            count++;
        }
       return checking(nums,i+1,count);
        
    }
}