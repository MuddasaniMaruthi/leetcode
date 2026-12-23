class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
        PriorityQueue<Integer>pq=new PriorityQueue<>(
            (a,b) ->{
                if(map.get(a)!=map.get(b)){
                    return map.get(a)-map.get(b);
                }
                else{
                    return b-a;
                }
            }
        );
         for(int key:map.keySet()){
            pq.add(key);
        }
        int []  ans=new int[nums.length];
        int i=0;
        while(!pq.isEmpty()){
            int ele=pq.poll();
            int k=map.get(ele);
            while(k>0){
                ans[i]=ele;

                i++;
                k--;
            }
            
        }
        return ans;
    }
}