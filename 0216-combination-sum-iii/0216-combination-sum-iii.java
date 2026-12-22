class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>>ans=new ArrayList<>();
        ArrayList<Integer>list=new ArrayList<>();
        int []combi={1,2,3,4,5,6,7,8,9};
        int index=0;
        solve(ans,list,combi,index,n,k);
        return ans;
    }
    static void solve(List<List<Integer>>ans, ArrayList<Integer>list,int []combi,int index,int n,int k){
          if(n==0&&list.size()==k){
            ans.add(new ArrayList<>(list));
            return;
          }
          if(index>=combi.length||n<0){
            return;
          }


        list.add(combi[index]);
        solve(ans,list,combi,index+1,n-combi[index],k);
        list.remove(list.size()-1);
        while(index+1<combi.length&&combi[index]==combi[index+1]){
            index++;
        }
          solve(ans,list,combi,index+1,n,k);
    }
}