class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>>ans=new ArrayList<>();
        ArrayList<Integer>list=new ArrayList<>();
        find(1,n,k,0,ans,list);
        return ans;
    }
    static void find(int i,int n,int k,int sum,List<List<Integer>>ans,ArrayList<Integer>list){
        if(sum==n&&list.size()==k){
                ans.add(new ArrayList<>(list));
                return ;
            }
        if(i>9){
            return ;
        }
        sum=sum+i;
        list.add(i);
        find(i+1,n,k,sum,ans,list);
        sum=sum-list.get(list.size()-1);
        list.remove(list.size()-1);
        find(i+1,n,k,sum,ans,list);
    }
}