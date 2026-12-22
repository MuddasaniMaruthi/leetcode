class Solution {
    public int minSetSize(int[] arr) {
        int n=arr.length;
        int temp=arr.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);

            }
            else{
                map.put(arr[i],1);
            }
        }
        PriorityQueue<Integer>pq=new PriorityQueue<>(
            (a,b) -> {
                return map.get(b)-map.get(a);
            }
        );
        for(int key:map.keySet()){
            pq.add(key);
        }
        int c=0;
        while(temp>n/2){
            int ele=pq.poll();
            c++;
            temp=temp-map.get(ele);

        }
        return c;
    }
}