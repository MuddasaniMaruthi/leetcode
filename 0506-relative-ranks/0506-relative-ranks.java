class Solution {
    public String[] findRelativeRanks(int[] score) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<score.length;i++){
            pq.add(score[i]);
        }
        HashMap<Integer,String>map=new HashMap<>();
        String [] arr=new String[score.length];
        for(int i=0;i<arr.length;i++){
           int ele=pq.poll();
           if(i==0){
            map.put(ele,"Gold Medal");
           }
           else if(i==1){
            map.put(ele,"Silver Medal");
           }
           else if(i==2){
            map.put(ele,"Bronze Medal");
           }
           else{
            map.put(ele,Integer.toString(i+1));
           }
        }
        for(int i=0;i<score.length;i++){
            arr[i]=map.get(score[i]);
        }
        return arr;
    }
}