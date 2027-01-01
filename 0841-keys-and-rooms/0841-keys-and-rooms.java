class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<rooms.size();i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<rooms.size();i++){
            for(int j=0;j<rooms.get(i).size();j++){
                adj.get(i).add(rooms.get(i).get(j));
            }
        }
        Queue<Integer>queue=new LinkedList<>();
        boolean [] visited=new boolean[rooms.size()];
        queue.add(0);
        visited[0]=true;
        while(!queue.isEmpty()){
            int node=queue.poll();
            for(int neigh:adj.get(node)){
                if(!visited[neigh]){
                    visited[neigh]=true;
                    queue.add(neigh);
                }
            }
        }
        for(int i=0;i<visited.length;i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
}