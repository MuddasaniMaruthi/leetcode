class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }
            else{
                map.put(ch,1);
            }
        }
        PriorityQueue<Character>pq=new PriorityQueue<>((a,b) -> map.get(b)-map.get(a));
        for(char key:map.keySet()){
            pq.add(key);
        }
        StringBuilder sb=new StringBuilder();
        while(!pq.isEmpty()){
            char ele=pq.poll();
            for(int i=0;i<map.get(ele);i++){
                sb.append(ele);
            }
        }
        return sb.toString();
    }
}