class Solution {
    int c=0;
    public int beautifulSubsets(int[] nums, int k) {
        c=0;
        ArrayList<Integer>list=new ArrayList<>();
        Arrays.sort(nums);
         find(0,nums,list,k);
         return c;
    }
    public  void find(int i,int [] nums,ArrayList<Integer>list,int k){
       
        if(i>=nums.length){
            if(!list.isEmpty()){
            c++;
            }
            return ;
        }
       boolean flag = true;

        for (int j = 0; j < list.size(); j++) {
            if (Math.abs((long)list.get(j) - nums[i]) == k) {
                flag = false;
                break;
            }
        }
        if(flag){
        list.add(nums[i]);
        find(i+1,nums,list,k);
        list.remove(list.size()-1);
        }
        
       find(i+1,nums,list,k);
    }
}