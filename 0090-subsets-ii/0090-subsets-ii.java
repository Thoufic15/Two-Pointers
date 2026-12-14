class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
       Arrays.sort(nums);
         List<List<Integer>>ans=new ArrayList<>();
        ArrayList<Integer>p=new ArrayList<>();
         subs(0,nums,p,ans);
         return ans;
        }
        public static void subs(int index,int[]nums,ArrayList<Integer>p,List<List<Integer>>ans){
            if(index==nums.length){ 
                ans.add(new ArrayList<>(p));
                return;
            }
            p.add(nums[index]);
       subs(index+1,nums,p,ans);
            p.remove(p.size()-1);
            index=index+1;
            while(index<nums.length&&nums[index]==nums[index-1]){
                index++;
            }
            subs(index,nums,p,ans);
        }
}