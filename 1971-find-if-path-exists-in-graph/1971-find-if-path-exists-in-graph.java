class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());

        }
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        Queue<Integer>queue=new LinkedList<>();
        queue.add(source);
        boolean [] visited=new boolean[n];
        visited[source]=true;
        while(!queue.isEmpty()){
            int node=queue.poll();
            if(node==destination){
                return true;
            }
            for(int neigh:adj.get(node)){
                if(!visited[neigh]){
                    visited[neigh]=true;
                    queue.add(neigh);
                }
            }
        }
        return false;
    }
}