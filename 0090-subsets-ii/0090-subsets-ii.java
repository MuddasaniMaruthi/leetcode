class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>ans=new ArrayList<>();
        ArrayList<Integer>list=new ArrayList<>();
        print(0,nums,ans,list);
        return ans;

    }
    static void print(int i,int [] nums, List<List<Integer>>ans,ArrayList<Integer>list){
            ans.add(new ArrayList<>(list));
        for(int index=i;index<nums.length;index++){
            if(index>i&&nums[index]==nums[index-1]){
                continue;
            }
            list.add(nums[index]);
            print(index+1,nums,ans,list);
            list.remove(list.size()-1);
        }
    }
}