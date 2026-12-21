class Solution {
    public int halveArray(int[] nums) {
        PriorityQueue<Double>pq=new PriorityQueue<>(Collections.reverseOrder());
        double sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            pq.add((double)nums[i]);
        }
        double hsum=sum/2;
        int c=0;
        while(sum>hsum){
            double ele=pq.poll();
            sum=sum-(ele/2);
            pq.add(ele/2);
            c++;

        }
        return c;
    }
}