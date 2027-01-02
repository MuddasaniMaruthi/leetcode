class Solution {
    public int findMaxFish(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int [] drow={-1,0,1,0};
        int [] dcol={0,1,0,-1};
        boolean[][] visited=new boolean[m][n];
        int max=Integer.MIN_VALUE;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!visited[i][j]&&grid[i][j]>0){
                    visited[i][j]=true;
                    int sum=dfs(i,j,drow,dcol,visited,grid);
                    max=Math.max(max,sum);
                }
            }
        }
        if(max==Integer.MIN_VALUE){
            return 0;
        }
        return max;
    }
    static int dfs(int sr,int sc,int[] drow,int [] dcol,boolean[][] visited,int[][] grid){
        int m=grid.length;
        int n=grid[0].length;
         int sum=grid[sr][sc];
        for(int i=0;i<4;i++){
            int row=sr+drow[i];
            int col=sc+dcol[i];
            if(row>=0&&row<m&&col>=0&&col<n&&!visited[row][col]&&grid[row][col]>0){
                visited[row][col]=true;
                sum+= dfs(row,col,drow,dcol,visited,grid);
            }
        }
         return sum;
    }
   
}