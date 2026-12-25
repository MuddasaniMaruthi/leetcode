class Solution {
    public int[] numberGame(int[] nums) {
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        for(int i=0;i<nums.length;i++){
            pq.add(nums[i]);
        }
        ArrayList<Integer>list=new ArrayList<>();
        while(pq.size()>0){
            int alice=pq.poll();
            int bob=pq.poll();
            list.add(bob);
            list.add(alice);
        }
        int [] arr=new int[nums.length];
        if(nums.length==0){
            return arr;
        }
        for(int i=0;i<arr.length;i++){
            arr[i]=list.get(i);
        }
        return arr;
    }
}