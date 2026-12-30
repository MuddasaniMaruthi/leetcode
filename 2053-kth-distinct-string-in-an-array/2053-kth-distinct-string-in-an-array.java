class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>map=new HashMap<>();
        HashSet<String>set=new LinkedHashSet<>();
        for(int i=0;i<arr.length;i++){
            String ch=arr[i];
            set.add(ch);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }
            else{
                map.put(ch,1);
            }
        }
        int c=k;
        for(String ch:set){
            if(map.get(ch)==1){
                c--;
                if(c==0){
                    return ch;
                }
            }
        }
        return "";
    }
}