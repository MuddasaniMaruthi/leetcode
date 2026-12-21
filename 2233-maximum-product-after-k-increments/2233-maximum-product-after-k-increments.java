class Solution {
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        for(int i=0;i<nums.length;i++){
            pq.add(nums[i]);
        }
        while(k>0){
                        k--;
            int ele=pq.poll();
            ele=ele+1;
            pq.add(ele);

        }
        long ans=1;
        int mod = 1000000007;
        while(!pq.isEmpty()){
            ans=(ans*pq.poll())%mod;
        }
        return (int)ans;
    }
}