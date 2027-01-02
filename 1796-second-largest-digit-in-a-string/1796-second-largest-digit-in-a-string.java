class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                if(!pq.contains(ch-'0')){
                pq.add(ch-'0');
                }
            }
        }
        if(pq.size()<=1){
            return -1;

        }
        int a=pq.poll();
        return pq.poll();
    }
}