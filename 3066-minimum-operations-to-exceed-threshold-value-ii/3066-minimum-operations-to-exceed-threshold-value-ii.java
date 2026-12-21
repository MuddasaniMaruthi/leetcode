class Solution {
    public int minOperations(int[] nums, int k) {
        if(nums.length<2){
            return 0;
        }
        PriorityQueue<Long>pq=new PriorityQueue<>();
        for(int i=0;i<nums.length;i++){
            pq.add((long)nums[i]);
        }
        long ans=0;
        int c=0;
        while(pq.size()>=2&&pq.peek()<k){
            long x=pq.poll();
            long y=pq.poll();
            ans=(x*2)+y;
            pq.add(ans);
            c++;
        }
        return c;
    }
}