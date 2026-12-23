class Solution {
    public String largestWordCount(String[] messages, String[] senders) {
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<senders.length;i++){
            int msg=messages[i].split(" ").length;
            if(map.containsKey(senders[i])){
                map.put(senders[i],map.get(senders[i])+msg);
            }
            else{
                map.put(senders[i],msg);
            }
        }
        PriorityQueue<String>pq=new PriorityQueue<>(
            (a,b) ->{
                if(map.get(a)!=map.get(b)){
                    return map.get(b)-map.get(a);
                }
                else{
                    return b.compareTo(a);
                }
            }
        );
        for(String key:map.keySet()){
            pq.add(key);
        }
        return pq.peek();
    }
    
}