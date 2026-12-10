class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
         Arrays.sort( candidates);
        List<List<Integer>> ans=new ArrayList<>();
        ArrayList<Integer>list=new ArrayList<>();
        print(0,candidates,ans,list,target);
        return ans;
    }
    static void print(int i,int [] candidates, List<List<Integer>> ans,ArrayList<Integer>list,int target){
        if(target==0){
            ans.add(new ArrayList<>(list));
            return ;
        }
        for(int index=i;index< candidates.length;index++){
            if(index>i&& candidates[index]== candidates[index-1]){
                continue;
            }
            if( candidates[index]>target){
                break;
            }
        
        list.add(candidates[index]);
        print(index+1,candidates,ans,list,target- candidates[index]);
        list.remove(list.size()-1);
        }
    }
}