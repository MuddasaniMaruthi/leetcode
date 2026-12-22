class Solution {
    public int minDeletion(String s, int k) {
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
       PriorityQueue<Character>pq=new PriorityQueue((a,b) -> {
       return map.get(a)-map.get(b);
       }
       );
       for(char key:map.keySet()){
        pq.add(key);
       }
       int c=0;
       while(pq.size()>k){
        char ele=pq.poll();
        c+=map.get(ele);
       }
       return c;
    }
}