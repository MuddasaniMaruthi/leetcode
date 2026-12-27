class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer>list=new ArrayList<>();
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            if(!map.containsKey(bulbs.get(i))){
                map.put(bulbs.get(i),1);
            }
            else{
                map.put(bulbs.get(i),map.get(bulbs.get(i))-1);
                if(map.get(bulbs.get(i))==0){
                    map.remove(bulbs.get(i));
                }
            }
        }
        for(int key:map.keySet()){
            list.add(key);
        }
        Collections.sort(list);
        return list;
    }
}