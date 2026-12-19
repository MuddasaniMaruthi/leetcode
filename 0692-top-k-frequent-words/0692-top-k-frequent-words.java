class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        ArrayList<String>list=new ArrayList<>();
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<words.length;i++){
            if(map.containsKey(words[i])){
                map.put(words[i],map.get(words[i])+1);
            }
            else{
                map.put(words[i],1);
            }
        }
        PriorityQueue<String>pq=new PriorityQueue<>((a,b) ->  {
    if(!map.get(a).equals(map.get(b))) {
        return map.get(b) - map.get(a);
    }
    return a.compareTo(b);
});
        for(String key:map.keySet()){
            pq.add(key);
        }
        while(k>0){
            list.add(pq.poll());
            k--;
        }
        return list;
    }
}