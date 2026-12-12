class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int c=0;
        int j=0;
        int sum=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(sum==goal){
                c++;
            }
            int com=sum-goal;
            if(map.containsKey(com)){
                c+=map.get(com);
            }
            if(map.containsKey(sum)){
                map.put(sum,map.get(sum)+1);
            }
            else{
                map.put(sum,1);
            }
        }
        return c;
    }
}