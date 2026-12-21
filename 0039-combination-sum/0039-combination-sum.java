class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>ans =new ArrayList<>();
        ArrayList<Integer>list=new ArrayList<>();
        Arrays.sort(candidates);
        int index=0;
       combination(candidates ,target,ans,list,index);
       return ans;
    }
    public static void combination(int[]candidates,int target, List<List<Integer>>ans, ArrayList<Integer>list,int index){
 if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if (target < 0 || index >= candidates.length) {
            return;
        }
       
       list.add(candidates[index]);
       combination(candidates,target-candidates[index],ans,list,index);
       list.remove(list.size()-1);
       combination(candidates,target,ans,list,index+1);
        
    }
}